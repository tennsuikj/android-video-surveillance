package com.example.surveillance;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class VideoPreviewActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            setContentView(R.layout.activity_player);
        } catch (Exception e) {
            Toast.makeText(this, "加载失败: " + e.getMessage(), Toast.LENGTH_LONG).show();
            finish();
            return;
        }

        String cameraName = getIntent().getStringExtra("camera_name");
        TextView tvTitle = findViewById(R.id.tvTitle);
        if (tvTitle != null) {
            tvTitle.setText(cameraName != null ? cameraName : "行政楼1层 C018");
        }

        // 返回按钮
        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        // 标签页切换
        findViewById(R.id.tabLive).setOnClickListener(v -> setSelectedTab(R.id.tabLive));
        findViewById(R.id.tabRecord).setOnClickListener(v -> setSelectedTab(R.id.tabRecord));
        findViewById(R.id.tabMessage).setOnClickListener(v -> setSelectedTab(R.id.tabMessage));
        findViewById(R.id.tabScene).setOnClickListener(v -> setSelectedTab(R.id.tabScene));

        // 默认选中实时
        setSelectedTab(R.id.tabLive);
    }

    private void setSelectedTab(int tabId) {
        findViewById(R.id.tabLive).setSelected(false);
        findViewById(R.id.tabRecord).setSelected(false);
        findViewById(R.id.tabMessage).setSelected(false);
        findViewById(R.id.tabScene).setSelected(false);
        findViewById(tabId).setSelected(true);

        // 选中加粗，未选中常规
        for (int id : new int[]{R.id.tabLive, R.id.tabRecord, R.id.tabMessage, R.id.tabScene}) {
            Button btn = findViewById(id);
            btn.setTypeface(null, btn.isSelected() ? android.graphics.Typeface.BOLD : android.graphics.Typeface.NORMAL);
        }
    }
}
