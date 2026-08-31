package com.example.surveillance.utils;

public class Constants {

    // API
    public static final String BASE_URL = "https://api.example.com/";

    // SIP
    public static final String SIP_DOMAIN = "example.com";
    public static final int SIP_PORT = 5060;
    public static final int HEARTBEAT_INTERVAL = 30_000;

    // Notification
    public static final String CHANNEL_ID_SIP = "sip_service";
    public static final String CHANNEL_NAME_SIP = "SIP服务";
    public static final int NOTIFICATION_ID_SIP = 1001;

    // File paths
    public static final String DIR_SCREENSHOTS = "Screenshots";
    public static final String DIR_RECORDINGS = "Recordings";

    // Intent extras
    public static final String EXTRA_CAMERA_ID = "camera_id";
    public static final String EXTRA_CAMERA_NAME = "camera_name";
    public static final String EXTRA_RECORD_ID = "record_id";

    // Login
    public static final String PREF_NAME = "surveillance_pref";
    public static final String KEY_TOKEN = "token";
    public static final String KEY_USERNAME = "username";
    public static final String KEY_IS_AUTO_LOGIN = "is_auto_login";
    public static final String KEY_SERVER_URL = "server_url";
    public static final String KEY_PASSWORD = "password";
    public static final String KEY_REMEMBER_PWD = "remember_password";
}
