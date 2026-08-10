package com.smarttour360.customer.ui.onboarding;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.lifecycle.ViewModelProvider;
import androidx.viewpager2.widget.ViewPager2;

import com.smarttour360.customer.R;
import com.smarttour360.customer.databinding.ActivityOnboardingBinding;

import java.util.ArrayList;
import java.util.List;

/**
 * Main Onboarding controller for the SmartTour360 Customer Application.
 *
 * <p>Orchestrates the 4-slide ViewPager2 presentation, dynamic pagination indicators,
 * Skip action, and transition to the authentication gateway upon completion.</p>
 */
public class OnboardingActivity extends AppCompatActivity {

    private static final String TAG = "OnboardingActivity";
    private static final int TOTAL_PAGES = 4;

    private ActivityOnboardingBinding binding;
    private OnboardingViewModel viewModel;
    private OnboardingAdapter adapter;
    private final List<ImageView> indicatorViews = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // 1. Configure edge-to-edge window insets
        configureSystemUi();

        // 2. Initialize ViewBinding
        binding = ActivityOnboardingBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // 3. Initialize ViewModel
        viewModel = new ViewModelProvider(this).get(OnboardingViewModel.class);

        // 4. Setup ViewPager2 & Adapter
        setupViewPager();

        // 5. Build dynamic pagination indicator dots
        setupPaginationIndicators();

        // 6. Setup Action Listeners
        setupActionListeners();

        // 7. Observe ViewModel state
        observeViewModel();
    }

    /**
     * Configures the system status bar to be transparent with dark icons
     * over the light onboarding header.
     */
    private void configureSystemUi() {
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
        WindowInsetsControllerCompat insetsController =
                WindowCompat.getInsetsController(getWindow(), getWindow().getDecorView());
        if (insetsController != null) {
            // true ensures dark status bar icons (clock, battery, Wi-Fi) over light header
            insetsController.setAppearanceLightStatusBars(true);
            insetsController.setAppearanceLightNavigationBars(true);
        }
    }

    /**
     * Configures ViewPager2 with adapter, offscreen page limit, and smooth page change callback.
     */
    private void setupViewPager() {
        adapter = new OnboardingAdapter();
        binding.viewPagerOnboarding.setAdapter(adapter);
        binding.viewPagerOnboarding.setOffscreenPageLimit(3);

        // Optional smooth page alpha/scale transformer
        binding.viewPagerOnboarding.setPageTransformer((page, position) -> {
            if (position < -1 || position > 1) {
                page.setAlpha(0f);
            } else if (position <= 0) {
                page.setAlpha(1f);
                page.setTranslationX(0f);
            } else {
                page.setAlpha(1f - (position * 0.3f));
            }
        });

        binding.viewPagerOnboarding.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                viewModel.setCurrentPage(position);
                updateIndicators(position);
            }
        });
    }

    /**
     * Dynamically creates the 4 pagination dots in the bottom indicator layout.
     */
    private void setupPaginationIndicators() {
        binding.layoutPaginationIndicators.removeAllViews();
        indicatorViews.clear();

        int size = getResources().getDimensionPixelSize(R.dimen.onboarding_indicator_size);
        int margin = getResources().getDimensionPixelSize(R.dimen.onboarding_indicator_margin);

        for (int i = 0; i < TOTAL_PAGES; i++) {
            ImageView indicator = new ImageView(this);
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                    (i == 0) ? getResources().getDimensionPixelSize(R.dimen.onboarding_indicator_active_width) : size,
                    size
            );
            params.setMargins(margin, 0, margin, 0);
            indicator.setLayoutParams(params);
            indicator.setImageDrawable(ContextCompat.getDrawable(
                    this,
                    (i == 0) ? R.drawable.bg_pagination_active : R.drawable.bg_pagination_inactive
            ));
            indicator.setContentDescription(getString(R.string.cd_onboarding_page_indicator));

            final int pageTarget = i;
            indicator.setOnClickListener(v -> binding.viewPagerOnboarding.setCurrentItem(pageTarget, true));

            binding.layoutPaginationIndicators.addView(indicator);
            indicatorViews.add(indicator);
        }
    }

    /**
     * Updates visual state and dimensions of pagination indicators upon page switch.
     *
     * @param activePosition Active 0-based page index.
     */
    private void updateIndicators(int activePosition) {
        int dotSize = getResources().getDimensionPixelSize(R.dimen.onboarding_indicator_size);
        int activeWidth = getResources().getDimensionPixelSize(R.dimen.onboarding_indicator_active_width);
        int margin = getResources().getDimensionPixelSize(R.dimen.onboarding_indicator_margin);

        for (int i = 0; i < indicatorViews.size(); i++) {
            ImageView indicator = indicatorViews.get(i);
            boolean isActive = (i == activePosition);

            LinearLayout.LayoutParams params = (LinearLayout.LayoutParams) indicator.getLayoutParams();
            params.width = isActive ? activeWidth : dotSize;
            params.height = dotSize;
            params.setMargins(margin, 0, margin, 0);
            indicator.setLayoutParams(params);

            indicator.setImageDrawable(ContextCompat.getDrawable(
                    this,
                    isActive ? R.drawable.bg_pagination_active : R.drawable.bg_pagination_inactive
            ));
        }
    }

    /**
     * Attaches click handlers to Skip and Next/Get Started buttons.
     */
    private void setupActionListeners() {
        // Skip Button Click
        binding.btnSkip.setOnClickListener(v -> viewModel.onSkipClicked());

        // Next / Get Started Button Click
        binding.btnNext.setOnClickListener(v -> {
            int nextIndex = viewModel.onNextClicked();
            if (nextIndex != -1) {
                binding.viewPagerOnboarding.setCurrentItem(nextIndex, true);
            }
        });
    }

    /**
     * Subscribes to ViewModel LiveData streams.
     */
    private void observeViewModel() {
        // Observe slides data
        viewModel.getOnboardingItems().observe(this, items -> {
            if (items != null) {
                adapter.submitList(items);
            }
        });

        // Observe last page state to toggle button text
        viewModel.getIsLastPage().observe(this, isLast -> {
            binding.btnNext.setText(isLast ? R.string.onboarding_get_started : R.string.onboarding_next);
        });

        // Observe navigation to Login screen upon completion or skip
        viewModel.getNavigateToLogin().observe(this, navigate -> {
            if (Boolean.TRUE.equals(navigate)) {
                navigateToLoginFlow();
            }
        });
    }

    /**
     * Centralized navigation dispatcher to Role Selection gateway.
     */
    private void navigateToLoginFlow() {
        Log.i(TAG, "Onboarding completed. Routing to RoleSelectionActivity.");
        Intent intent = new Intent(OnboardingActivity.this, com.smarttour360.customer.ui.role.RoleSelectionActivity.class);
        startActivity(intent);
        finish();
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        binding = null; // Prevent memory leaks
    }
}
