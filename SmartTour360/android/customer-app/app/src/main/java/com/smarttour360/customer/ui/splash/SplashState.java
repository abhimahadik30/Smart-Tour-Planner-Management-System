package com.smarttour360.customer.ui.splash;

/**
 * Represents the distinct lifecycle states and navigation outcomes
 * emitted by the {@link SplashViewModel} during application startup.
 */
public enum SplashState {
    /**
     * Application is executing initial startup tasks (caching, configuration, asset readiness).
     */
    LOADING,

    /**
     * User has installed the application for the first time.
     * Directs navigation to the Onboarding walkthrough flow.
     */
    NAVIGATE_TO_ONBOARDING,

    /**
     * Returning user who is currently unauthenticated or session has expired.
     * Directs navigation to the Login / Registration gateway.
     */
    NAVIGATE_TO_LOGIN,

    /**
     * Active authenticated customer session detected.
     * Directs navigation straight to Customer Main Dashboard.
     */
    NAVIGATE_TO_HOME
}
