package com.example.surveillance;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.example.surveillance.utils.PermissionUtils;
import com.example.surveillance.utils.PreferencesManager;

public class LoginActivity extends AppCompatActivity {

    private LoginViewModel loginViewModel;
    private Button btnLogin;
    private FrameLayout flLoading;
    private CheckBox cbRememberPwd;
    private EditText etUsername, etPassword;
    private ImageButton btnClearPwd, btnTogglePwd;
    private boolean isPasswordVisible = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_login);

        init();

        btnTogglePwd.setOnClickListener(v -> togglePasswordVisibility());
        btnClearPwd.setOnClickListener(v -> etPassword.setText(""));
        btnLogin.setOnClickListener(v -> performLogin());

        initAutoFillOnUsernameMatch();
        observeResult();

        if (!PermissionUtils.hasAllPermissions(this)) {
            PermissionUtils.requestAllPermissions(this);
        }

    }

    // 功能：初始化
    private void init() {
        loginViewModel = new ViewModelProvider(this).get(LoginViewModel.class);
        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        flLoading = findViewById(R.id.flLoading);
        cbRememberPwd = findViewById(R.id.cbRememberPwd);
        btnClearPwd = findViewById(R.id.btnClearPwd);
        btnTogglePwd = findViewById(R.id.btnTogglePwd);
    }
    // 功能：控制密码是否可见
    private void togglePasswordVisibility() {
        isPasswordVisible = !isPasswordVisible;
        if (isPasswordVisible) {
            etPassword.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
        } else {
            etPassword.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
        etPassword.setSelection(etPassword.getText().length());
        btnTogglePwd.setImageResource(isPasswordVisible
                ? R.drawable.ic_visibility
                : R.drawable.ic_visibility_off);
        btnTogglePwd.getDrawable().setTint(getColor(R.color.white));
    }

    // 功能：登录校验，并调用登录接口
    private void performLogin() {
        String username = etUsername.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        if (TextUtils.isEmpty(username)) {
            Toast.makeText(this, "请输入账号", Toast.LENGTH_SHORT).show();
            return;
        }
        if (TextUtils.isEmpty(password)) {
            Toast.makeText(this, "请输入密码", Toast.LENGTH_SHORT).show();
            return;
        }

        flLoading.setVisibility(View.VISIBLE);
        loginViewModel.login(username, password);
    }

    // 功能：自动填充密码
    private void initAutoFillOnUsernameMatch() {
        PreferencesManager pm = PreferencesManager.getInstance(this);

        etUsername.addTextChangedListener(new android.text.TextWatcher() {
            private boolean selfChange = false;

            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {}
            @Override public void afterTextChanged(android.text.Editable s) {
                if (selfChange) return;
                selfChange = true;
                String input = s.toString().trim();
                boolean matched = !TextUtils.isEmpty(input)
                        && pm.isRememberPassword(input);
                if (matched) {
                    PreferencesManager.Credential cred = pm.getCredential(input);
                    if (cred != null && !TextUtils.isEmpty(cred.getPassword())) {
                        etPassword.setText(cred.getPassword());
                        cbRememberPwd.setChecked(true);
                    }
                } else {
                    etPassword.setText("");
                }
                selfChange = false;
            }
        });

        cbRememberPwd.setOnCheckedChangeListener((buttonView, isChecked) -> {
            String name = etUsername.getText().toString().trim();
            if (isChecked) {
                pm.setCredential(name, etPassword.getText().toString(), true);
            } else if (!TextUtils.isEmpty(name)) {
                pm.clearPassword(name);
            }
        });

        etPassword.addTextChangedListener(new android.text.TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {}
            @Override public void afterTextChanged(android.text.Editable s) {
                if (cbRememberPwd.isChecked()) {
                    String name = etUsername.getText().toString().trim();
                    if (!TextUtils.isEmpty(name)) {
                        pm.setCredential(name, s.toString(), true);
                    }
                }
            }
        });
    }

    // 功能：观察登录结果
    private void observeResult() {
        loginViewModel.getLoginResult().observe(this, result -> {
            flLoading.setVisibility(View.GONE);
            if (result == null) return;
            switch (result.status) {
                case SUCCESS:
                    PreferencesManager pm = PreferencesManager.getInstance(this);
                    String name = etUsername.getText().toString().trim();
                    String pwd = etPassword.getText().toString().trim();
                    if (cbRememberPwd.isChecked()) {
                        pm.setCredential(name, pwd, true);
                    } else {
                        pm.clearPassword(name);
                    }
                    Intent intent = new Intent(this, MainActivity.class);
                    intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    startActivity(intent);
                    finish();
                    break;
                case ERROR:
                    Toast.makeText(this, result.message, Toast.LENGTH_SHORT).show();
                    break;
                case LOADING:
                    flLoading.setVisibility(View.VISIBLE);
                    break;
            }
        });
    }
}
