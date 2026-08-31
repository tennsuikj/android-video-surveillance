package com.example.surveillance.entity;

import com.google.gson.annotations.SerializedName;

public class CameraDTO {
    @SerializedName("cameraId")
    private String cameraId;

    @SerializedName("name")
    private String name;

    @SerializedName("ipAddress")
    private String ipAddress;

    @SerializedName("port")
    private int port;

    @SerializedName("rtspUrl")
    private String rtspUrl;

    @SerializedName("username")
    private String username;

    @SerializedName("groupId")
    private String groupId;

    @SerializedName("groupName")
    private String groupName;

    @SerializedName("status")
    private int status;

    @SerializedName("resolution")
    private String resolution;

    @SerializedName("manufacturer")
    private String manufacturer;

    @SerializedName("model")
    private String model;

    @SerializedName("hasPtz")
    private boolean hasPtz;

    @SerializedName("hasAudio")
    private boolean hasAudio;

    public String getCameraId() { return cameraId; }
    public String getName() { return name; }
    public String getIpAddress() { return ipAddress; }
    public int getPort() { return port; }
    public String getRtspUrl() { return rtspUrl; }
    public String getUsername() { return username; }
    public String getGroupId() { return groupId; }
    public String getGroupName() { return groupName; }
    public int getStatus() { return status; }
    public String getResolution() { return resolution; }
    public String getManufacturer() { return manufacturer; }
    public String getModel() { return model; }
    public boolean isHasPtz() { return hasPtz; }
    public boolean isHasAudio() { return hasAudio; }

    public void setCameraId(String cameraId) { this.cameraId = cameraId; }
    public void setName(String name) { this.name = name; }
    public void setIpAddress(String ipAddress) { this.ipAddress = ipAddress; }
    public void setPort(int port) { this.port = port; }
    public void setRtspUrl(String rtspUrl) { this.rtspUrl = rtspUrl; }
    public void setUsername(String username) { this.username = username; }
    public void setGroupId(String groupId) { this.groupId = groupId; }
    public void setGroupName(String groupName) { this.groupName = groupName; }
    public void setStatus(int status) { this.status = status; }
    public void setHasPtz(boolean hasPtz) { this.hasPtz = hasPtz; }
    public void setHasAudio(boolean hasAudio) { this.hasAudio = hasAudio; }
}
