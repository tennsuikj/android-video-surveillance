package com.example.surveillance.utils;

import android.content.Context;
import android.content.SharedPreferences;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Map;

import static com.example.surveillance.utils.Constants.*;

public class PreferencesManager {

    private static PreferencesManager instance;
    private final SharedPreferences prefs;
    private final Gson gson = new Gson();

    private static final String KEY_CREDENTIALS = "credentials_map";

    private PreferencesManager(Context context) {
        prefs = context.getApplicationContext()
                .getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    public static synchronized PreferencesManager getInstance(Context context) {
        if (instance == null) {
            instance = new PreferencesManager(context);
        }
        return instance;
    }

    private Map<String, Credential> getCredentials() {
        String json = prefs.getString(KEY_CREDENTIALS, null);
        if (json == null) return new HashMap<>();
        Type type = new TypeToken<Map<String, Credential>>() {}.getType();
        Map<String, Credential> map = gson.fromJson(json, type);
        return map != null ? map : new HashMap<>();
    }

    private void saveCredentials(Map<String, Credential> map) {
        prefs.edit().putString(KEY_CREDENTIALS, gson.toJson(map)).apply();
    }

    public void setCredential(String username, String password, boolean rememberPassword) {
        Map<String, Credential> map = getCredentials();
        if (password == null) password = "";
        map.put(username, new Credential(password, rememberPassword));
        saveCredentials(map);
    }

    public Credential getCredential(String username) {
        return getCredentials().get(username);
    }

    public void clearPassword(String username) {
        Map<String, Credential> map = getCredentials();
        Credential cred = map.get(username);
        if (cred != null) {
            cred.password = "";
            cred.rememberPassword = false;
            saveCredentials(map);
        }
    }

    public boolean isRememberPassword(String username) {
        Credential cred = getCredentials().get(username);
        return cred != null && cred.rememberPassword && !cred.password.isEmpty();
    }

    public void setToken(String token) {
        prefs.edit().putString(KEY_TOKEN, token).apply();
    }

    public String getToken() {
        return prefs.getString(KEY_TOKEN, null);
    }

    public void setUsername(String username) {
        prefs.edit().putString(KEY_USERNAME, username).apply();
    }

    public String getUsername() {
        return prefs.getString(KEY_USERNAME, "");
    }

    public void setPassword(String password) {
        prefs.edit().putString(KEY_PASSWORD, password).apply();
    }

    public String getPassword() {
        return prefs.getString(KEY_PASSWORD, "");
    }

    public void setRememberPassword(boolean remember) {
        prefs.edit().putBoolean(KEY_REMEMBER_PWD, remember).apply();
    }

    public boolean isRememberPassword() {
        return prefs.getBoolean(KEY_REMEMBER_PWD, false);
    }

    public void setAutoLogin(boolean autoLogin) {
        prefs.edit().putBoolean(KEY_IS_AUTO_LOGIN, autoLogin).apply();
    }

    public boolean isAutoLogin() {
        return prefs.getBoolean(KEY_IS_AUTO_LOGIN, false);
    }

    public void setServerUrl(String url) {
        prefs.edit().putString(KEY_SERVER_URL, url).apply();
    }

    public String getServerUrl() {
        return prefs.getString(KEY_SERVER_URL, BASE_URL);
    }

    public void clear() {
        prefs.edit().clear().apply();
    }

    public static class Credential {
        private String password;
        private boolean rememberPassword;

        public Credential() {}

        public Credential(String password, boolean rememberPassword) {
            this.password = password;
            this.rememberPassword = rememberPassword;
        }

        public String getPassword() { return password; }
        public void setPassword(String password) { this.password = password; }
        public boolean isRememberPassword() { return rememberPassword; }
        public void setRememberPassword(boolean rememberPassword) { this.rememberPassword = rememberPassword; }
    }
}
