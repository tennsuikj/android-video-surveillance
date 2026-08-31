package com.example.surveillance.entity;

import com.google.gson.annotations.SerializedName;

public class GroupDTO {
    @SerializedName("groupId")
    private String groupId;

    @SerializedName("name")
    private String name;

    @SerializedName("cameraCount")
    private int cameraCount;

    public String getGroupId() { return groupId; }
    public String getName() { return name; }
    public int getCameraCount() { return cameraCount; }
}
