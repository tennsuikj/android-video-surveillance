package com.example.surveillance.utils;

import com.example.surveillance.entity.CameraEntity;
import com.example.surveillance.entity.GroupEntity;

import java.util.ArrayList;
import java.util.List;

public class MockDataProvider {

    public static boolean USE_MOCK = true;

    public static List<CameraEntity> getMockCameraList() {
        List<CameraEntity> list = new ArrayList<>();
        String[][] cameras = {
                {"CAM001", "行政楼 1层 C019", "192.168.1.10", "行政办公楼"},
                {"CAM002", "行政楼 2层 C020", "192.168.1.11", "行政办公楼"},
                {"CAM003", "行政楼 3层 C021", "192.168.1.12", "行政办公楼"},
                {"CAM004", "行政楼 1层 C022", "192.168.1.13", "行政办公楼"},
                {"CAM005", "教学楼 1层 C001", "192.168.1.14", "公共教学楼"},
                {"CAM006", "教学楼 2层 C002", "192.168.1.15", "公共教学楼"},
                {"CAM007", "教学楼 3层 C003", "192.168.1.16", "公共教学楼"},
                {"CAM008", "主广场 东 C004", "192.168.1.17", "1号主广场"},
                {"CAM009", "主广场 西 C005", "192.168.1.18", "1号主广场"},
                {"CAM010", "行政楼 1层 C023", "192.168.1.19", "行政办公楼"},
                {"CAM011", "行政楼 2层 C024", "192.168.1.20", "行政办公楼"},
                {"CAM012", "教学楼 1层 C006", "192.168.1.21", "公共教学楼"},
        };
        for (String[] c : cameras) {
            CameraEntity e = new CameraEntity();
            e.setCameraId(c[0]);
            e.setName(c[1]);
            e.setIpAddress(c[2]);
            e.setPort(554);
            e.setRtspUrl("rtsp://" + c[2] + ":554/stream1");
            e.setGroupName(c[3]);
            e.setGroupId("group_" + c[3]);
            e.setManufacturer("海康威视");
            e.setModel("DS-2CD2T47G2-L");
            e.setStatus(1);
            e.setResolution("1920x1080");
            e.setHasPtz(true);
            e.setHasAudio(true);
            e.setUpdateTime(System.currentTimeMillis());
            list.add(e);
        }
        return list;
    }

    public static List<GroupEntity> getMockGroupList() {
        List<GroupEntity> list = new ArrayList<>();
        String[][] groups = {
                {"group_行政办公楼", "行政办公楼", "5"},
                {"group_公共教学楼", "公共教学楼", "4"},
                {"group_1号主广场", "1号主广场", "2"},
        };
        for (String[] g : groups) {
            GroupEntity e = new GroupEntity();
            e.setGroupId(g[0]);
            e.setName(g[1]);
            e.setCameraCount(Integer.parseInt(g[2]));
            e.setUpdateTime(System.currentTimeMillis());
            list.add(e);
        }
        return list;
    }
}
