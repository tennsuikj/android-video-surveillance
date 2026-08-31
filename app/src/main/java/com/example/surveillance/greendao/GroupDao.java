package com.example.surveillance.greendao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import com.example.surveillance.entity.GroupEntity;

import java.util.List;

@Dao
public interface GroupDao {

    @Query("SELECT * FROM tb_group")
    List<GroupEntity> getAll();

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertOrReplaceAll(List<GroupEntity> groups);

    @Query("DELETE FROM tb_group")
    void deleteAll();
}
