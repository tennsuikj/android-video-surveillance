package com.example.surveillance.greendao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import com.example.surveillance.entity.CameraEntity;

import java.util.List;

@Dao
public interface CameraDao {

    @Query("SELECT * FROM tb_camera ORDER BY update_time DESC")
    List<CameraEntity> getAll();

    @Query("SELECT * FROM tb_camera WHERE camera_id = :cameraId LIMIT 1")
    CameraEntity getByCameraId(String cameraId);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertOrReplace(CameraEntity camera);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertOrReplaceAll(List<CameraEntity> cameras);

    @Delete
    void delete(CameraEntity camera);

    @Query("DELETE FROM tb_camera")
    void deleteAll();
}
