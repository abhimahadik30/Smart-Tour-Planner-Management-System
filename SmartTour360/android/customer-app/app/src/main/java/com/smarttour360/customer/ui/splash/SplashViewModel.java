package com.smarttour360.customer.ui.splash;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.smarttour360.customer.data.local.OnboardingPreferences;

/**
 * Architectural ViewModel responsible for managing startup initialization,
 * session determination, and routing logic for the SmartTour360 Customer Application.
 */
public class SplashViewModel extends AndroidViewModel {

    private static final String PREFS_NAME = "smarttour360_customer_prefs";
    private static final String KEY_AUTH_TOKEN = "key_auth_token";

    /**
     * Minimum splash duration (in milliseconds) for smooth branding presentation.
     */
    private static final long SPLASH_TRANSITION_DELAY_MS = 2000L;

    private final MutableLiveData<SplashState> splashState = new MutableLiveData<>(SplashState.LOADING);
    private final Handler splashHandler = new Handler(Looper.getMainLooper());
    private final OnboardingPreferences onboardingPreferences;
    private Runnable splashRunnable;

    public SplashViewModel(@NonNull Application application) {
        super(application);
        this.onboardingPreferences = OnboardingPreferences.getInstance(application);
        initializeAppStartup();
    }

    /**
     * Provides an observable {@link LiveData} stream of {@link SplashState}.
     */
    public LiveData<SplashState> getSplashState() {
        return splashState;
    }

    /**
     * Executes initial bootstrapping routine:
     * Dispatches appropriate navigation state after splash branding display.
     */
    private void initializeAppStartup() {
        splashRunnable = () -> {
            SplashState resolvedState = evaluateNavigationRoute();
            splashState.setValue(resolvedState);
        };

        splashHandler.postDelayed(splashRunnable, SPLASH_TRANSITION_DELAY_MS);
    }

    /**
     * Evaluates application entry route:
     * - First priority: Onboarding Flow (Screens 2–5).
     * - Once authentication is implemented: Authenticated Home or Login gateway.
     *
     * @return Resolved {@link SplashState} target.
     */
    private SplashState evaluateNavigationRoute() {
        Context context = getApplication().getApplicationContext();
        SharedPreferences preferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);

        boolean isOnboardingDone = onboardingPreferences.isOnboardingCompleted();
        String authToken = preferences.getString(KEY_AUTH_TOKEN, null);

        // 1. If active authenticated session exists, navigate directly to Customer Home
        if (authToken != null && !authToken.trim().isEmpty()) {
            return SplashState.NAVIGATE_TO_HOME;
        }

        // 2. If onboarding has not been completed, or currently developing onboarding flow,
        // navigate to Onboarding walkthrough
        if (!isOnboardingDone) {
            return SplashState.NAVIGATE_TO_ONBOARDING;
        }

        // 3. For current development & testing of Onboarding screens, route to OnboardingActivity
        // (Will route to NAVIGATE_TO_LOGIN once LoginActivity is implemented)
        return SplashState.NAVIGATE_TO_ONBOARDING;
    }

    @Override
    protected void onCleared() {
        super.onCleared();
        if (splashRunnable != null) {
            splashHandler.removeCallbacks(splashRunnable);
        }
    }
}
