package com.smarttour360.customer.utils;

import android.content.Context;
import android.content.SharedPreferences;

/**
 * Session management wrapper providing user profile and authentication helpers.
 */
public class SessionManager {

    private static final String PREF_NAME = "smarttour360_user_session";
    private static final String KEY_USER_ID = "key_user_id";
    private static final String KEY_USER_NAME = "key_user_name";
    private static final String KEY_USER_MOBILE = "key_user_mobile";
    private static final String KEY_USER_EMAIL = "key_user_email";
    private static final String KEY_USER_ROLE = "key_user_role";
    private static final String KEY_JWT_TOKEN = "key_jwt_token";
    private static final String KEY_IS_LOGGED_IN = "key_is_logged_in";

    private static volatile SessionManager instance;
    private final SharedPreferences preferences;

    private SessionManager(Context context) {
        this.preferences = context.getApplicationContext()
                .getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    public static SessionManager getInstance(Context context) {
        if (instance == null) {
            synchronized (SessionManager.class) {
                if (instance == null) {
                    instance = new SessionManager(context);
                }
            }
        }
        return instance;
    }

    public void saveUserSession(Long userId, String name, String mobile, String email, String role, String token) {
        preferences.edit()
                .putLong(KEY_USER_ID, userId != null ? userId : -1L)
                .putString(KEY_USER_NAME, name != null ? name : "Explorer")
                .putString(KEY_USER_MOBILE, mobile)
                .putString(KEY_USER_EMAIL, email)
                .putString(KEY_USER_ROLE, role)
                .putString(KEY_JWT_TOKEN, token)
                .putBoolean(KEY_IS_LOGGED_IN, true)
                .apply();
    }

    public String getUserName() {
        return preferences.getString(KEY_USER_NAME, "Sanika");
    }

    public String getGreeting() {
        String name = getUserName();
        return "Hello, " + name + " 👋";
    }

    public boolean isLoggedIn() {
        return preferences.getBoolean(KEY_IS_LOGGED_IN, false);
    }

    public String getToken() {
        return preferences.getString(KEY_JWT_TOKEN, null);
    }

    public void clearSession() {
        preferences.edit().clear().apply();
    }
}
