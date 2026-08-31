package com.example.surveillance.entity;

import com.google.gson.annotations.SerializedName;

public class LoginResponse {
    @SerializedName("code")
    private int code;

    @SerializedName("message")
    private String message;

    @SerializedName("data")
    private LoginData data;

    public int getCode() { return code; }
    public String getMessage() { return message; }
    public LoginData getData() { return data; }

    public static class LoginData {
        @SerializedName("token")
        private String token;

        @SerializedName("username")
        private String username;

        @SerializedName("userId")
        private String userId;

        @SerializedName("serverUrl")
        private String serverUrl;

        public String getToken() { return token; }
        public String getUsername() { return username; }
        public String getUserId() { return userId; }
        public String getServerUrl() { return serverUrl; }
    }
}
