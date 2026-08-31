package com.example.surveillance;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.surveillance.entity.UserEntity;
import com.example.surveillance.greendao.AppDatabase;

public class LoginViewModel extends ViewModel {

    private final MutableLiveData<AuthRepository.Result> loginResult = new MutableLiveData<>();

    public LiveData<AuthRepository.Result> getLoginResult() {
        return loginResult;
    }

    public void login(String username, String password) {
        if (username == null || username.trim().isEmpty()) {
            loginResult.setValue(AuthRepository.Result.error("请输入用户名"));
            return;
        }
        if (password == null || password.trim().isEmpty()) {
            loginResult.setValue(AuthRepository.Result.error("请输入密码"));
            return;
        }

        loginResult.setValue(AuthRepository.Result.loading());
        new android.os.Handler(android.os.Looper.getMainLooper()).postDelayed(() -> {
            UserEntity user = AppDatabase.getInstance(
                    SurveillanceApplication.getInstance()).userDao()
                    .login(username.trim(), password);
            if (user != null) {
                loginResult.setValue(AuthRepository.Result.success(null));
            } else {
                loginResult.setValue(AuthRepository.Result.error("账号或密码错误"));
            }
        }, 500);
    }
}
