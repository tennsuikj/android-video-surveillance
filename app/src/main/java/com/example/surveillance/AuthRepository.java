package com.example.surveillance;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.example.surveillance.entity.LoginRequest;
import com.example.surveillance.entity.LoginResponse;
import com.example.surveillance.entity.UserEntity;
import com.example.surveillance.greendao.AppDatabase;
import com.example.surveillance.greendao.UserDao;
import com.example.surveillance.utils.PreferencesManager;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AuthRepository {

//    private final SurveillanceApi api;
//    private final UserDao userDao;
//    private final PreferencesManager preferencesManager;
//
//    public AuthRepository() {
//        this.preferencesManager = PreferencesManager.getInstance(SurveillanceApplication.getInstance());
//        this.api = RetrofitClient.getInstance(preferencesManager).getApi();
//        this.userDao = SurveillanceApplication.getInstance().getAppDatabase().userDao();
//    }

//    public LiveData<Result<LoginResponse>> login(String username, String password) {
//        MutableLiveData<Result<LoginResponse>> result = new MutableLiveData<>();
//        result.setValue(Result.loading());
//
//        api.login(new LoginRequest(username, password)).enqueue(new Callback<LoginResponse>() {
//            @Override
//            public void onResponse(Call<LoginResponse> call, Response<LoginResponse> response) {
//                if (response.isSuccessful() && response.body() != null) {
//                    LoginResponse loginResponse = response.body();
//                    if (loginResponse.getCode() == 200 && loginResponse.getData() != null) {
//                        String token = loginResponse.getData().getToken();
//                        preferencesManager.setToken(token);
//                        preferencesManager.setUsername(username);
//
//                        UserEntity user = new UserEntity();
//                        user.setUsername(username);
//                        user.setToken(token);
//                        user.setServerUrl(loginResponse.getData().getServerUrl());
//                        user.setLastLoginTime(System.currentTimeMillis());
//                        user.setAutoLogin(true);
//                        userDao.insertOrReplace(user);
//
//                        result.setValue(Result.success(loginResponse));
//                    } else {
//                        result.setValue(Result.error(loginResponse.getMessage()));
//                    }
//                } else {
//                    result.setValue(Result.error("登录失败: " + response.code()));
//                }
//            }
//
//            @Override
//            public void onFailure(Call<LoginResponse> call, Throwable t) {
//                result.setValue(Result.error("网络错误: " + t.getMessage()));
//            }
//        });
//
//        return result;
//    }
//
//    public boolean hasSavedUser() {
//        return userDao.count() > 0;
//    }
//
//    public UserEntity getSavedUser() {
//        return userDao.getSavedUser();
//    }
//
//    public void logout() {
//        preferencesManager.clear();
//        userDao.deleteAll();
//        RetrofitClient.reset();
//    }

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
