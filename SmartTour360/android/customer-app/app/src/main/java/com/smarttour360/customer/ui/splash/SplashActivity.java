package com.smarttour360.customer.ui.splash;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.splashscreen.SplashScreen;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.lifecycle.ViewModelProvider;

import com.smarttour360.customer.R;
import com.smarttour360.customer.databinding.ActivitySplashBinding;
import com.smarttour360.customer.ui.onboarding.OnboardingActivity;

/**
 * Main launch Activity for the SmartTour360 Customer Application.
 *
 * <p>Integrates with AndroidX {@link SplashScreen} API, initializes ViewBinding,
 * runs entrance animations, and routes to {@link OnboardingActivity} or Login.</p>
 */
public class SplashActivity extends AppCompatActivity {

    private static final String TAG = "SplashActivity";

    private ActivitySplashBinding binding;
    private SplashViewModel viewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        // 1. Install AndroidX Core SplashScreen API prior to super.onCreate()
        SplashScreen splashScreen = SplashScreen.installSplashScreen(this);

        super.onCreate(savedInstanceState);

        // 2. Configure edge-to-edge immersive presentation
        configureEdgeToEdgeDisplay();

        // 3. Initialize ViewBinding
        binding = ActivitySplashBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // 4. Initialize ViewModel
        viewModel = new ViewModelProvider(this).get(SplashViewModel.class);

        // 5. Trigger entrance micro-animations
        startEntranceAnimations();

        // 6. Observe startup & navigation state
        observeViewModel();
    }

    /**
     * Configures edge-to-edge window drawing and ensures light (white) status bar icons
     * over the scenic dark-to-translucent gradient background.
     */
    private void configureEdgeToEdgeDisplay() {
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
        WindowInsetsControllerCompat insetsController =
                WindowCompat.getInsetsController(getWindow(), getWindow().getDecorView());
        if (insetsController != null) {
            insetsController.setAppearanceLightStatusBars(false);
            insetsController.setAppearanceLightNavigationBars(false);
        }
    }

    /**
     * Applies subtle, coordinated entrance animations to branding elements and progress spinner.
     */
    private void startEntranceAnimations() {
        Animation slideUpFade = AnimationUtils.loadAnimation(this, R.anim.slide_up_fade);
        Animation fadeIn = AnimationUtils.loadAnimation(this, R.anim.fade_in);

        binding.layoutBrandingContainer.startAnimation(slideUpFade);
        binding.layoutLoadingContainer.startAnimation(fadeIn);
    }

    /**
     * Subscribes to the {@link SplashViewModel}'s state stream.
     */
    private void observeViewModel() {
        viewModel.getSplashState().observe(this, splashState -> {
            if (splashState == null) return;
            handleSplashNavigation(splashState);
        });
    }

    /**
     * Handles routing decisions emitted by the ViewModel.
     *
     * @param state Current {@link SplashState} emitted by ViewModel.
     */
    private void handleSplashNavigation(SplashState state) {
        switch (state) {
            case LOADING:
                Log.d(TAG, "Application startup in progress...");
                break;

            case NAVIGATE_TO_ONBOARDING:
                Log.i(TAG, "Uncompleted onboarding detected -> Routing to OnboardingActivity.");
                Intent onboardingIntent = new Intent(SplashActivity.this, OnboardingActivity.class);
                startActivity(onboardingIntent);
                finish();
                overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
                break;

            case NAVIGATE_TO_LOGIN:
                Log.i(TAG, "Unauthenticated session -> Routing to Login / Authentication.");
                navigateToPlaceholder("LoginActivity (Planned)");
                break;

            case NAVIGATE_TO_HOME:
                Log.i(TAG, "Active session detected -> Routing to Customer Home Dashboard.");
                navigateToPlaceholder("CustomerHomeActivity (Planned)");
                break;
        }
    }

    /**
     * Placeholder dispatcher for upcoming screens.
     */
    private void navigateToPlaceholder(String destinationName) {
        Log.i(TAG, "Splash navigation completed -> Target: " + destinationName);
        Toast.makeText(this, "Navigating to: " + destinationName, Toast.LENGTH_SHORT).show();
        // finish();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        binding = null;
    }
}
