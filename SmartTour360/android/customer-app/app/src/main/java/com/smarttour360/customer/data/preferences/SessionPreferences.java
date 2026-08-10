package com.smarttour360.customer.data.preferences;

import android.content.Context;
import android.content.SharedPreferences;

import com.smarttour360.customer.model.RoleType;

/**
 * Centralized persistent preferences manager for session credentials,
 * onboarding status, and selected role preferences across SmartTour360.
 */
public class SessionPreferences {

    private static final String PREFS_NAME = "smarttour360_session_prefs";
    private static final String KEY_SELECTED_ROLE = "key_selected_role";
    private static final String KEY_ONBOARDING_COMPLETED = "key_onboarding_completed";
    private static final String KEY_AUTH_TOKEN = "key_auth_token";

    private static volatile SessionPreferences instance;
    private final SharedPreferences sharedPreferences;

    private SessionPreferences(Context context) {
        this.sharedPreferences = context.getApplicationContext()
                .getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
    }

    public static SessionPreferences getInstance(Context context) {
        if (instance == null) {
            synchronized (SessionPreferences.class) {
                if (instance == null) {
                    instance = new SessionPreferences(context);
                }
            }
        }
        return instance;
    }

    /**
     * Persists the user's selected role preference for UI routing.
     *
     * @param role Selected {@link RoleType}.
     */
    public void saveSelectedRole(RoleType role) {
        if (role != null) {
            sharedPreferences.edit().putString(KEY_SELECTED_ROLE, role.name()).apply();
        }
    }

    /**
     * Retrieves the stored role preference. Defaults to {@link RoleType#CUSTOMER}.
     *
     * @return Stored {@link RoleType}.
     */
    public RoleType getSelectedRole() {
        String roleName = sharedPreferences.getString(KEY_SELECTED_ROLE, RoleType.CUSTOMER.name());
        try {
            return RoleType.valueOf(roleName);
        } catch (IllegalArgumentException e) {
            return RoleType.CUSTOMER;
        }
    }

    public boolean isOnboardingCompleted() {
        return sharedPreferences.getBoolean(KEY_ONBOARDING_COMPLETED, false);
    }

    public void setOnboardingCompleted(boolean completed) {
        sharedPreferences.edit().putBoolean(KEY_ONBOARDING_COMPLETED, completed).apply();
    }

    public String getAuthToken() {
        return sharedPreferences.getString(KEY_AUTH_TOKEN, null);
    }

    public void saveAuthToken(String token) {
        sharedPreferences.edit().putString(KEY_AUTH_TOKEN, token).apply();
    }

    public void clearSession() {
        sharedPreferences.edit().clear().apply();
    }
}
