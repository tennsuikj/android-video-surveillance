package com.example.surveillance.greendao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import com.example.surveillance.entity.UserEntity;

import java.util.List;

@Dao
public interface UserDao {

    @Query("SELECT * FROM tb_user WHERE username = :username AND password = :password LIMIT 1")
    UserEntity login(String username, String password);

    @Query("SELECT * FROM tb_user LIMIT 1")
    UserEntity getSavedUser();

    @Query("SELECT COUNT(*) FROM tb_user")
    int count();

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertOrReplace(UserEntity user);

    @Delete
    void delete(UserEntity user);

    @Query("DELETE FROM tb_user")
    void deleteAll();
}
