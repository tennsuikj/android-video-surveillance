package com.example.surveillance;

import android.app.Application;

import com.example.surveillance.entity.UserEntity;
import com.example.surveillance.greendao.AppDatabase;

public class SurveillanceApplication extends Application {

    private static SurveillanceApplication instance;
    private AppDatabase appDatabase;

    @Override
    public void onCreate() {
        super.onCreate();
        instance = this;
        appDatabase = AppDatabase.getInstance(this);
        appDatabase.getOpenHelper().getWritableDatabase();

        new Thread(() -> {
            if (appDatabase.userDao().count() == 0) {
                UserEntity user = new UserEntity();
                user.setUsername("admin1");
                user.setPassword("123456");
                user.setToken("debug_token");
                user.setServerUrl("https://api.example.com/");
                user.setAutoLogin(true);
                user.setLastLoginTime(System.currentTimeMillis());
                appDatabase.userDao().insertOrReplace(user);

                UserEntity user2 = new UserEntity();
                user2.setUsername("admin2");
                user2.setPassword("123456");
                user2.setToken("debug_token2");
                user2.setServerUrl("https://api.example.com/");
                user2.setAutoLogin(false);
                user2.setLastLoginTime(System.currentTimeMillis());
                appDatabase.userDao().insertOrReplace(user2);
            }
        }).start();
    }

    public static SurveillanceApplication getInstance() {
        return instance;
    }

    public AppDatabase getAppDatabase() {
        return appDatabase;
    }
}
