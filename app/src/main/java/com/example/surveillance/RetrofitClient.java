package com.example.surveillance;

import com.example.surveillance.utils.PreferencesManager;

import java.util.concurrent.TimeUnit;

import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class RetrofitClient {

    private static RetrofitClient instance;
    private final SurveillanceApi api;
    private final OkHttpClient okHttpClient;

    private RetrofitClient(PreferencesManager preferencesManager) {
        HttpLoggingInterceptor loggingInterceptor = new HttpLoggingInterceptor();
        loggingInterceptor.setLevel(HttpLoggingInterceptor.Level.BODY);

        okHttpClient = new OkHttpClient.Builder()
                .addInterceptor(new AuthInterceptor(preferencesManager))
                .addInterceptor(loggingInterceptor)
                .connectTimeout(30, TimeUnit.SECONDS)
                .readTimeout(30, TimeUnit.SECONDS)
                .writeTimeout(30, TimeUnit.SECONDS)
                .build();

        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(preferencesManager.getServerUrl())
                .client(okHttpClient)
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        api = retrofit.create(SurveillanceApi.class);
    }

    public static synchronized RetrofitClient getInstance(PreferencesManager preferencesManager) {
        if (instance == null) {
            instance = new RetrofitClient(preferencesManager);
        }
        return instance;
    }

    public SurveillanceApi getApi() { return api; }
    public OkHttpClient getOkHttpClient() { return okHttpClient; }

    public static void reset() { instance = null; }
}
