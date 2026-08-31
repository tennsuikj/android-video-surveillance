package com.example.surveillance;

import com.example.surveillance.entity.ApiResponse;
import com.example.surveillance.entity.CameraDTO;
import com.example.surveillance.entity.GroupDTO;
import com.example.surveillance.entity.LoginRequest;
import com.example.surveillance.entity.LoginResponse;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

public interface SurveillanceApi {

    @POST("api/login")
    Call<LoginResponse> login(@Body LoginRequest request);

    @POST("api/logout")
    Call<ApiResponse<Void>> logout();

    @GET("api/camera/list")
    Call<ApiResponse<ApiResponse.PageInfo<CameraDTO>>> getCameraList(
            @Query("page") int page,
            @Query("size") int size,
            @Query("keyword") String keyword,
            @Query("groupId") String groupId
    );

    @GET("api/camera/detail")
    Call<ApiResponse<CameraDTO>> getCameraDetail(@Query("cameraId") String cameraId);

    @GET("api/group/list")
    Call<ApiResponse<List<GroupDTO>>> getGroupList();
}
