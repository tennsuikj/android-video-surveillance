package com.example.surveillance.adapter;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.example.surveillance.R;
import com.example.surveillance.entity.CameraEntity;
import com.example.surveillance.VideoPreviewActivity;

import java.util.List;

public class CameraAdapter extends RecyclerView.Adapter<CameraAdapter.ViewHolder> {

    private List<CameraEntity> data;

    // 功能：列表缓存容器，缓存item内控件，避免重复findViewById，提升滑动性能
    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvName;
        ImageView ivStatus, ivPreviewPlaceholder;

        ViewHolder(View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvCameraName);
            ivStatus = itemView.findViewById(R.id.ivStatus);
            ivPreviewPlaceholder = itemView.findViewById(R.id.ivPreviewPlaceholder);
        }
    }

    public void setData(List<CameraEntity> data) {
        this.data = data;
        notifyDataSetChanged();
    }

    // 功能：创建item条目布局，只在列表首次加载、需要新建条目时执行
    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_camera, parent, false);
        return new ViewHolder(view);
    }

    // 功能：绑定数据到复用的item控件，列表滑动时反复执行
    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        CameraEntity camera = data.get(position);
        holder.tvName.setText(camera.getName());
        holder.ivStatus.setBackgroundTintList(
                android.content.res.ColorStateList.valueOf(camera.getStatus() == 1 ? 0xFF10B981 : 0xFF9CA3AF));

        holder.ivPreviewPlaceholder.setImageResource(R.mipmap.camera_item_background);
//        holder.ivPreviewPlaceholder.setBackgroundResource(R.drawable.bg_frosted_yellow);

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(holder.itemView.getContext(), VideoPreviewActivity.class);
            intent.putExtra("camera_id", camera.getCameraId());
            intent.putExtra("camera_name", camera.getName());
            holder.itemView.getContext().startActivity(intent);
        });
    }

    // 功能：返回列表总条数，RecyclerView靠这个值渲染条目数量
    @Override
    public int getItemCount() { return data == null ? 0 : data.size(); }


}
