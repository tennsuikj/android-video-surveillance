package com.example.surveillance.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "tb_camera")
public class CameraEntity {

    @PrimaryKey(autoGenerate = true)
    private Long id;

    @ColumnInfo(name = "camera_id")
    private String cameraId;

    @ColumnInfo(name = "name")
    private String name;

    @ColumnInfo(name = "ip_address")
    private String ipAddress;

    @ColumnInfo(name = "port")
    private int port;

    @ColumnInfo(name = "rtsp_url")
    private String rtspUrl;

    @ColumnInfo(name = "username")
    private String username;

    @ColumnInfo(name = "group_id")
    private String groupId;

    @ColumnInfo(name = "group_name")
    private String groupName;

    @ColumnInfo(name = "status")
    private int status;

    @ColumnInfo(name = "resolution")
    private String resolution;

    @ColumnInfo(name = "manufacturer")
    private String manufacturer;

    @ColumnInfo(name = "model")
    private String model;

    @ColumnInfo(name = "has_ptz")
    private boolean hasPtz;

    @ColumnInfo(name = "has_audio")
    private boolean hasAudio;

    @ColumnInfo(name = "update_time")
    private long updateTime;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getCameraId() { return cameraId; }
    public void setCameraId(String cameraId) { this.cameraId = cameraId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getIpAddress() { return ipAddress; }
    public void setIpAddress(String ipAddress) { this.ipAddress = ipAddress; }
    public int getPort() { return port; }
    public void setPort(int port) { this.port = port; }
    public String getRtspUrl() { return rtspUrl; }
    public void setRtspUrl(String rtspUrl) { this.rtspUrl = rtspUrl; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getGroupId() { return groupId; }
    public void setGroupId(String groupId) { this.groupId = groupId; }
    public String getGroupName() { return groupName; }
    public void setGroupName(String groupName) { this.groupName = groupName; }
    public int getStatus() { return status; }
    public void setStatus(int status) { this.status = status; }
    public String getResolution() { return resolution; }
    public void setResolution(String resolution) { this.resolution = resolution; }
    public String getManufacturer() { return manufacturer; }
    public void setManufacturer(String manufacturer) { this.manufacturer = manufacturer; }
    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }
    public boolean isHasPtz() { return hasPtz; }
    public void setHasPtz(boolean hasPtz) { this.hasPtz = hasPtz; }
    public boolean isHasAudio() { return hasAudio; }
    public void setHasAudio(boolean hasAudio) { this.hasAudio = hasAudio; }
    public long getUpdateTime() { return updateTime; }
    public void setUpdateTime(long updateTime) { this.updateTime = updateTime; }
}
