package com.smarttour360.customer.ui.role;

import android.os.Bundle;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.smarttour360.customer.R;
import com.smarttour360.customer.databinding.ActivityRoleSelectionBinding;

/**
 * Main Role Selection screen controller for the SmartTour360 ecosystem.
 *
 * <p>Presents a clean, data-driven card list enabling customers, drivers, tour guides,
 * and administrators to access their respective application portals.</p>
 */
public class RoleSelectionActivity extends AppCompatActivity {

    private ActivityRoleSelectionBinding binding;
    private RoleSelectionViewModel viewModel;
    private RoleSelectionAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // 1. Configure edge-to-edge system insets
        configureSystemUi();

        // 2. Initialize ViewBinding
        binding = ActivityRoleSelectionBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // 3. Initialize ViewModel
        viewModel = new ViewModelProvider(this).get(RoleSelectionViewModel.class);

        // 4. Setup RecyclerView & Reusable Adapter
        setupRecyclerView();

        // 5. Setup Action Listeners
        setupActionListeners();

        // 6. Trigger Entrance Micro-Animations
        startEntranceAnimations();

        // 7. Observe ViewModel State
        observeViewModel();
    }

    /**
     * Configures transparent status bar with dark icons over the light background.
     */
    private void configureSystemUi() {
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
        WindowInsetsControllerCompat insetsController =
                WindowCompat.getInsetsController(getWindow(), getWindow().getDecorView());
        if (insetsController != null) {
            insetsController.setAppearanceLightStatusBars(true);
            insetsController.setAppearanceLightNavigationBars(true);
        }
    }

    /**
     * Configures the RecyclerView for vertical scrolling of role cards.
     */
    private void setupRecyclerView() {
        adapter = new RoleSelectionAdapter(roleItem -> viewModel.onRoleSelected(roleItem));
        binding.rvRoleCards.setLayoutManager(new LinearLayoutManager(this));
        binding.rvRoleCards.setAdapter(adapter);
    }

    /**
     * Attaches click handlers for secondary controls.
     */
    private void setupActionListeners() {
        binding.layoutSettingsNote.setOnClickListener(v -> {
            // TODO: Connect with SettingsActivity in future milestone
            Toast.makeText(this, "Settings -> Role Switching (Planned)", Toast.LENGTH_SHORT).show();
        });
    }

    /**
     * Triggers subtle entrance animations on the header and cards.
     */
    private void startEntranceAnimations() {
        Animation fadeIn = AnimationUtils.loadAnimation(this, R.anim.role_fade_in);
        Animation slideUp = AnimationUtils.loadAnimation(this, R.anim.role_slide_up);

        binding.layoutHeaderContainer.startAnimation(fadeIn);
        binding.rvRoleCards.startAnimation(slideUp);
    }

    /**
     * Subscribes to ViewModel LiveData streams.
     */
    private void observeViewModel() {
        // Observe role cards collection
        viewModel.getRoleItems().observe(this, items -> {
            if (items != null) {
                adapter.submitList(items);
            }
        });

        // Observe role selection events
        viewModel.getSelectedRoleEvent().observe(this, role -> {
            if (role != null) {
                RoleNavigator.navigateToRole(this, role);
            }
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        binding = null; // Clean ViewBinding to prevent memory leaks
    }
}
