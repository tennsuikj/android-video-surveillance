package com.example.surveillance;

import com.example.surveillance.utils.PreferencesManager;

import java.io.IOException;

import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

public class AuthInterceptor implements Interceptor {

    private final PreferencesManager preferencesManager;

    public AuthInterceptor(PreferencesManager preferencesManager) {
        this.preferencesManager = preferencesManager;
    }

    @Override
    public Response intercept(Chain chain) throws IOException {
        String token = preferencesManager.getToken();
        Request original = chain.request();

        if (token != null) {
            Request.Builder builder = original.newBuilder()
                    .header("Authorization", "Bearer " + token)
                    .header("Content-Type", "application/json");
            return chain.proceed(builder.build());
        }

        return chain.proceed(original);
    }
}
