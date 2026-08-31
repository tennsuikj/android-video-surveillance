package com.example.surveillance.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "tb_group")
public class GroupEntity {

    @PrimaryKey(autoGenerate = true)
    private Long id;

    @ColumnInfo(name = "group_id")
    private String groupId;

    @ColumnInfo(name = "name")
    private String name;

    @ColumnInfo(name = "camera_count")
    private int cameraCount;

    @ColumnInfo(name = "update_time")
    private long updateTime;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getGroupId() { return groupId; }
    public void setGroupId(String groupId) { this.groupId = groupId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getCameraCount() { return cameraCount; }
    public void setCameraCount(int cameraCount) { this.cameraCount = cameraCount; }
    public long getUpdateTime() { return updateTime; }
    public void setUpdateTime(long updateTime) { this.updateTime = updateTime; }
}
