package com.example.surveillance;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.example.surveillance.entity.CameraDTO;
import com.example.surveillance.entity.CameraEntity;
import com.example.surveillance.entity.GroupDTO;
import com.example.surveillance.entity.GroupEntity;
import com.example.surveillance.greendao.AppDatabase;
import com.example.surveillance.greendao.CameraDao;
import com.example.surveillance.greendao.GroupDao;
import com.example.surveillance.entity.ApiResponse;
import com.example.surveillance.utils.MockDataProvider;
import com.example.surveillance.utils.PreferencesManager;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class CameraRepository {

    private final SurveillanceApi api;
    private final CameraDao cameraDao;
    private final GroupDao groupDao;
    private final PreferencesManager preferencesManager;

    public CameraRepository() {
        this.preferencesManager = PreferencesManager.getInstance(SurveillanceApplication.getInstance());
        this.api = RetrofitClient.getInstance(preferencesManager).getApi();
        AppDatabase db = SurveillanceApplication.getInstance().getAppDatabase();
        this.cameraDao = db.cameraDao();
        this.groupDao = db.groupDao();
    }

    // 功能：获取设备列表
    public LiveData<Result<List<CameraEntity>>> getCameraList(int page, int size, String keyword, String groupId) {
        if (MockDataProvider.USE_MOCK) {
            return getMockCameraList(groupId);
        }

        MutableLiveData<Result<List<CameraEntity>>> result = new MutableLiveData<>();
        result.setValue(Result.loading());

        api.getCameraList(page, size, keyword, groupId).enqueue(new Callback<ApiResponse<ApiResponse.PageInfo<CameraDTO>>>() {
            @Override
            public void onResponse(Call<ApiResponse<ApiResponse.PageInfo<CameraDTO>>> call,
                                   Response<ApiResponse<ApiResponse.PageInfo<CameraDTO>>> response) {
                if (response.isSuccessful() && response.body() != null && response.body().isSuccess()) {
                    List<CameraDTO> dtoList = response.body().getData().getList();
                    List<CameraEntity> entities = new ArrayList<>();
                    if (dtoList != null) {
                        for (CameraDTO dto : dtoList) {
                            CameraEntity entity = convertToEntity(dto);
                            entities.add(entity);
                            cameraDao.insertOrReplace(entity);
                        }
                    }
                    result.setValue(Result.success(entities));
                } else {
                    List<CameraEntity> cached = getLocalCameraList();
                    if (!cached.isEmpty()) {
                        result.setValue(Result.success(cached));
                    } else {
                        result.setValue(Result.error("获取设备列表失败"));
                    }
                }
            }

            @Override
            public void onFailure(Call<ApiResponse<ApiResponse.PageInfo<CameraDTO>>> call, Throwable t) {
                List<CameraEntity> cached = getLocalCameraList();
                if (!cached.isEmpty()) {
                    result.setValue(Result.success(cached));
                } else {
                    result.setValue(Result.error("网络错误: " + t.getMessage()));
                }
            }
        });

        return result;
    }

    public LiveData<Result<List<GroupEntity>>> getGroupList() {
        if (MockDataProvider.USE_MOCK) {
            return getMockGroupList();
        }

        MutableLiveData<Result<List<GroupEntity>>> result = new MutableLiveData<>();

        api.getGroupList().enqueue(new Callback<ApiResponse<List<GroupDTO>>>() {
            @Override
            public void onResponse(Call<ApiResponse<List<GroupDTO>>> call,
                                   Response<ApiResponse<List<GroupDTO>>> response) {
                if (response.isSuccessful() && response.body() != null && response.body().isSuccess()) {
                    List<GroupDTO> dtoList = response.body().getData();
                    List<GroupEntity> entities = new ArrayList<>();
                    if (dtoList != null) {
                        for (GroupDTO dto : dtoList) {
                            GroupEntity entity = new GroupEntity();
                            entity.setGroupId(dto.getGroupId());
                            entity.setName(dto.getName());
                            entity.setCameraCount(dto.getCameraCount());
                            entity.setUpdateTime(System.currentTimeMillis());
                            entities.add(entity);
                        }
                        groupDao.deleteAll();
                        groupDao.insertOrReplaceAll(entities);
                    }
                    result.setValue(Result.success(entities));
                } else {
                    List<GroupEntity> cached = groupDao.getAll();
                    result.setValue(cached.isEmpty() ? Result.error("获取分组失败") : Result.success(cached));
                }
            }

            @Override
            public void onFailure(Call<ApiResponse<List<GroupDTO>>> call, Throwable t) {
                List<GroupEntity> cached = groupDao.getAll();
                result.setValue(cached.isEmpty() ? Result.error("网络错误: " + t.getMessage()) : Result.success(cached));
            }
        });

        return result;
    }

    public List<CameraEntity> getLocalCameraList() {
        return cameraDao.getAll();
    }

    private LiveData<Result<List<CameraEntity>>> getMockCameraList(String groupId) {
        MutableLiveData<Result<List<CameraEntity>>> result = new MutableLiveData<>();
        result.setValue(Result.loading());
        new android.os.Handler(android.os.Looper.getMainLooper()).postDelayed(() -> {
            List<CameraEntity> all = MockDataProvider.getMockCameraList();
            if (groupId != null) {
                List<CameraEntity> filtered = new ArrayList<>();
                for (CameraEntity e : all) {
                    if (groupId.equals(e.getGroupId())) {
                        filtered.add(e);
                    }
                }
                result.setValue(Result.success(filtered));
            } else {
                result.setValue(Result.success(all));
            }
        }, 800);
        return result;
    }

    private LiveData<Result<List<GroupEntity>>> getMockGroupList() {
        MutableLiveData<Result<List<GroupEntity>>> result = new MutableLiveData<>();
        result.setValue(Result.loading());
        new android.os.Handler(android.os.Looper.getMainLooper()).postDelayed(() -> {
            result.setValue(Result.success(MockDataProvider.getMockGroupList()));
        }, 500);
        return result;
    }

    private CameraEntity convertToEntity(CameraDTO dto) {
        CameraEntity entity = new CameraEntity();
        entity.setCameraId(dto.getCameraId());
        entity.setName(dto.getName());
        entity.setIpAddress(dto.getIpAddress());
        entity.setPort(dto.getPort());
        entity.setRtspUrl(dto.getRtspUrl());
        entity.setUsername(dto.getUsername());
        entity.setGroupId(dto.getGroupId());
        entity.setGroupName(dto.getGroupName());
        entity.setStatus(dto.getStatus());
        entity.setResolution(dto.getResolution());
        entity.setManufacturer(dto.getManufacturer());
        entity.setModel(dto.getModel());
        entity.setHasPtz(dto.isHasPtz());
        entity.setHasAudio(dto.isHasAudio());
        entity.setUpdateTime(System.currentTimeMillis());
        return entity;
    }

    public static class Result<T> {
        public enum Status { SUCCESS, ERROR, LOADING }
        public final Status status;
        public final T data;
        public final String message;

        private Result(Status status, T data, String message) {
            this.status = status;
            this.data = data;
            this.message = message;
        }

        public static <T> Result<T> success(T data) {
            return new Result<>(Status.SUCCESS, data, null);
        }

        public static <T> Result<T> error(String message) {
            return new Result<>(Status.ERROR, null, message);
        }

        public static <T> Result<T> loading() {
            return new Result<>(Status.LOADING, null, null);
        }
    }
}
