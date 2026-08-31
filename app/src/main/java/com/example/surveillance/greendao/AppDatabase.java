package com.example.surveillance.greendao;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.example.surveillance.entity.CameraEntity;
import com.example.surveillance.entity.GroupEntity;
import com.example.surveillance.entity.UserEntity;

@Database(entities = {UserEntity.class, CameraEntity.class, GroupEntity.class},
        version = 4, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {

    private static volatile AppDatabase instance;

    public abstract CameraDao cameraDao();
    public abstract GroupDao groupDao();
    public abstract UserDao userDao();

    public static AppDatabase getInstance(Context context) {
        if (instance == null) {
            synchronized (AppDatabase.class) {
                if (instance == null) {
                    instance = Room.databaseBuilder(context.getApplicationContext(),
                                    AppDatabase.class, "surveillance.db")
                            .fallbackToDestructiveMigration()
                            .allowMainThreadQueries()
                            .build();
                }
            }
        }
        return instance;
    }
}
