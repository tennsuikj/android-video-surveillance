package com.example.surveillance;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.Gravity;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.surveillance.adapter.CameraAdapter;
import com.example.surveillance.entity.GroupEntity;
import com.example.surveillance.utils.PreferencesManager;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    // 控件
    private CameraListViewModel viewModel;
    private RecyclerView recyclerView;
    private LinearLayout tabContainer;
    private View emptyView, loadingView;
    private ImageView ivFilter;
    private EditText etSearch;
    private CameraAdapter cameraAdapter;
    private String selectedTab = "全部";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        init();

        observeData();

    }
    // 功能：初始化
    private void init() {
        recyclerView = findViewById(R.id.recyclerView);
        emptyView = findViewById(R.id.emptyView);
        etSearch = findViewById(R.id.etSearch);
        tabContainer = findViewById(R.id.tabContainer);
        loadingView = findViewById(R.id.loadingView);
        ivFilter = findViewById(R.id.ivFilter);
        cameraAdapter = new CameraAdapter();
        viewModel = new ViewModelProvider(this).get(CameraListViewModel.class);
        recyclerView.setLayoutManager(new GridLayoutManager(this, 3));
        recyclerView.setAdapter(cameraAdapter);
        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}

            @Override
            public void afterTextChanged(Editable s) {
                viewModel.search(s.toString().trim());
            }
        });

    }

    // 功能：渲染分组Tab标签
    private void setupTabs(List<GroupEntity> groups) {
        if (tabContainer == null) return;
        tabContainer.removeAllViews();
        tabContainer.addView(createTabItem("全部", selectedTab.equals("全部")));
        if (groups != null) {
            for (GroupEntity group : groups) {
                String name = group.getName();
                tabContainer.addView(createTabItem(name, selectedTab.equals(name)));
            }
        }
    }

    // 功能：创建单个Tab文本控件
    private View createTabItem(String text, boolean selected) {
        TextView tv = new TextView(this);
        tv.setText(text);
        tv.setGravity(Gravity.CENTER);
        tv.setTextSize(13);
        tv.setSingleLine(true);
        tv.setPadding(24, 8, 24, 8);

        if (selected) {
            tv.setTextColor(ContextCompat.getColor(this, R.color.tab_active));
            tv.setTypeface(null, android.graphics.Typeface.BOLD);
        } else {
            tv.setTextColor(0xFF999999);
            tv.setTypeface(null, android.graphics.Typeface.NORMAL);
        }
        // 点击事件，显示相应的摄像头列表
        tv.setOnClickListener(v -> {
            selectedTab = text;
            setupTabs(viewModel.getGroups().getValue());
            if ("全部".equals(text)) {
                viewModel.filterByGroup(null);
            } else {
                List<GroupEntity> groups = viewModel.getGroups().getValue();
                if (groups != null) {
                    for (GroupEntity g : groups) {
                        if (text.equals(g.getName())) {
                            viewModel.filterByGroup(g.getGroupId());
                            break;
                        }
                    }
                }
            }
        });
        return tv;
    }

    // 功能：监听摄像头列表与分组数据
    private void observeData() {
        viewModel.getCameraList().observe(this, result -> {
            if (loadingView != null) loadingView.setVisibility(View.GONE);
            switch (result.status) {
                case SUCCESS:
                    cameraAdapter.setData(result.data);
                    recyclerView.setVisibility(View.VISIBLE);
                    boolean isEmpty = result.data == null || result.data.isEmpty();
                    emptyView.setVisibility(isEmpty ? View.VISIBLE : View.GONE);
                    break;
                case ERROR:
                    emptyView.setVisibility(View.VISIBLE);
                    break;
                case LOADING:
                    if (loadingView != null) loadingView.setVisibility(View.VISIBLE);
                    recyclerView.setVisibility(View.GONE);
                    break;
            }
        });

        viewModel.getGroups().observe(this, groups -> {
            if (groups != null) setupTabs(groups);
        });

        // 加载数据
        viewModel.loadData();
    }

//    @Override
//    public boolean onCreateOptionsMenu(Menu menu) {
//        getMenuInflater().inflate(R.menu.menu_main, menu);
//        return true;
//    }
//
//    @Override
//    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
//        int id = item.getItemId();
//        if (id == R.id.action_logout) {
//            logout();
//            return true;
//        }
//        return super.onOptionsItemSelected(item);
//    }

    private void logout() {
        PreferencesManager.getInstance(this).clear();
        Intent intent = new Intent(this, LoginActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
}
