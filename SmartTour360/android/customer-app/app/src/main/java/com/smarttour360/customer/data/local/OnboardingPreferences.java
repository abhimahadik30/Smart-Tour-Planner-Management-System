package com.smarttour360.customer.data.local;

import android.content.Context;
import android.content.SharedPreferences;

/**
 * Centralized local storage manager for Onboarding and application launch state.
 *
 * <p>Encapsulates all SharedPreferences operations to ensure single responsibility
 * and seamless testability.</p>
 */
public class OnboardingPreferences {

    private static final String PREFS_NAME = "smarttour360_customer_prefs";
    private static final String KEY_ONBOARDING_COMPLETED = "key_onboarding_completed";
    private static final String KEY_IS_FIRST_TIME_USER = "key_is_first_time_user";

    private static volatile OnboardingPreferences instance;
    private final SharedPreferences sharedPreferences;

    private OnboardingPreferences(Context context) {
        this.sharedPreferences = context.getApplicationContext()
                .getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
    }

    /**
     * Obtains the thread-safe singleton instance of {@link OnboardingPreferences}.
     *
     * @param context Application context.
     * @return Singleton instance.
     */
    public static OnboardingPreferences getInstance(Context context) {
        if (instance == null) {
            synchronized (OnboardingPreferences.class) {
                if (instance == null) {
                    instance = new OnboardingPreferences(context);
                }
            }
        }
        return instance;
    }

    /**
     * Checks if the customer has already viewed or skipped onboarding.
     *
     * @return true if onboarding was completed, false otherwise.
     */
    public boolean isOnboardingCompleted() {
        return sharedPreferences.getBoolean(KEY_ONBOARDING_COMPLETED, false);
    }

    /**
     * Persists onboarding completion flag to prevent displaying the walkthrough on future launches.
     *
     * @param completed boolean indicating completion status.
     */
    public void setOnboardingCompleted(boolean completed) {
        sharedPreferences.edit()
                .putBoolean(KEY_ONBOARDING_COMPLETED, completed)
                .putBoolean(KEY_IS_FIRST_TIME_USER, !completed)
                .apply();
    }

    /**
     * Resets onboarding state (useful for debug testing or user logout reset).
     */
    public void resetOnboarding() {
        sharedPreferences.edit()
                .remove(KEY_ONBOARDING_COMPLETED)
                .remove(KEY_IS_FIRST_TIME_USER)
                .apply();
    }
}
