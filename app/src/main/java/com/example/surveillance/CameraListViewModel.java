package com.example.surveillance;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.surveillance.entity.CameraEntity;
import com.example.surveillance.entity.GroupEntity;

import java.util.ArrayList;
import java.util.List;

public class CameraListViewModel extends ViewModel {

    private final CameraRepository cameraRepository;
    private final MutableLiveData<CameraRepository.Result<List<CameraEntity>>> cameraList = new MutableLiveData<>();
    private final MutableLiveData<List<GroupEntity>> groups = new MutableLiveData<>();
    private List<CameraEntity> allCameras = new ArrayList<>();

    public CameraListViewModel() {
        this.cameraRepository = new CameraRepository();
    }

    public LiveData<CameraRepository.Result<List<CameraEntity>>> getCameraList() {
        return cameraList;
    }

    public LiveData<List<GroupEntity>> getGroups() {
        return groups;
    }

    public void loadData() {
        loadCameras();
        loadGroups();
    }

    public void refresh() {
        loadCameras();
        loadGroups();
    }

    private void loadCameras() {
        cameraList.setValue(CameraRepository.Result.loading());
        cameraRepository.getCameraList(1, 50, null, null).observeForever(result -> {
            cameraList.postValue(result);
            if (result.status == CameraRepository.Result.Status.SUCCESS && result.data != null) {
                allCameras = result.data;
            }
        });
    }

    private void loadGroups() {
        cameraRepository.getGroupList().observeForever(result -> {
            if (result.status == CameraRepository.Result.Status.SUCCESS) {
                groups.postValue(result.data);
            }
        });
    }

    public void search(String keyword) {
        if (keyword == null || keyword.isEmpty()) {
            cameraList.setValue(CameraRepository.Result.success(allCameras));
            return;
        }

        List<CameraEntity> filtered = new ArrayList<>();
        for (CameraEntity e : allCameras) {
            if (e.getName() != null && e.getName().toLowerCase().contains(keyword.toLowerCase())) {
                filtered.add(e);
            }
        }
        cameraList.setValue(CameraRepository.Result.success(filtered));
    }

    public void filterByGroup(String groupId) {
        if (groupId == null) {
            cameraList.setValue(CameraRepository.Result.success(allCameras));
            return;
        }

        List<CameraEntity> filtered = new ArrayList<>();
        for (CameraEntity e : allCameras) {
            if (groupId.equals(e.getGroupId())) {
                filtered.add(e);
            }
        }
        cameraList.setValue(CameraRepository.Result.success(filtered));
    }
}
