package com.smarttour360.customer.ui.auth.login;

import android.os.Bundle;
import android.text.Editable;
import android.text.InputType;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.lifecycle.ViewModelProvider;

import com.google.android.material.snackbar.Snackbar;
import com.smarttour360.customer.R;
import com.smarttour360.customer.data.model.AuthState;
import com.smarttour360.customer.databinding.ActivityCustomerLoginBinding;

/**
 * Controller for the Customer Login screen in SmartTour360.
 *
 * <p>Handles input field validation, password reveal toggle, loading indicators,
 * social logins, guest access, and navigation routing to registration/forgot password.</p>
 */
public class LoginActivity extends AppCompatActivity {

    private ActivityCustomerLoginBinding binding;
    private LoginViewModel viewModel;
    private boolean isPasswordVisible = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // 1. Configure edge-to-edge system insets
        configureSystemUi();

        // 2. Initialize ViewBinding
        binding = ActivityCustomerLoginBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // 3. Initialize ViewModel
        viewModel = new ViewModelProvider(this).get(LoginViewModel.class);

        // 4. Setup Input Watchers & Controls
        setupInputListeners();

        // 5. Setup Action Click Listeners
        setupActionListeners();

        // 6. Observe ViewModel State
        observeViewModel();
    }

    /**
     * Configures transparent status bar with dark icons for high contrast.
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
     * Sets up TextWatchers and password toggle listeners.
     */
    private void setupInputListeners() {
        // Clear mobile error as soon as user types
        binding.etMobileNumber.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                viewModel.clearMobileError();
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        // Clear password error as soon as user types
        binding.etPassword.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                viewModel.clearPasswordError();
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        // Show / Hide Password toggle
        binding.ivPasswordToggle.setOnClickListener(v -> togglePasswordVisibility());
    }

    /**
     * Toggles between textPassword and visible password input modes.
     */
    private void togglePasswordVisibility() {
        isPasswordVisible = !isPasswordVisible;
        if (isPasswordVisible) {
            binding.etPassword.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);
            binding.ivPasswordToggle.setImageResource(R.drawable.ic_visibility_eye);
        } else {
            binding.etPassword.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
            binding.ivPasswordToggle.setImageResource(R.drawable.ic_visibility_off_eye);
        }
        // Move cursor to the end
        binding.etPassword.setSelection(binding.etPassword.getText().length());
    }

    /**
     * Attaches click handlers to primary and secondary actions.
     */
    private void setupActionListeners() {
        // Primary Login Button
        binding.btnLogin.setOnClickListener(v -> {
            String mobile = binding.etMobileNumber.getText().toString();
            String password = binding.etPassword.getText().toString();
            viewModel.login(mobile, password);
        });

        // Forgot Password Link
        binding.tvForgotPassword.setOnClickListener(v -> viewModel.onForgotPasswordClicked());

        // Google Sign-In Button
        binding.btnGoogleLogin.setOnClickListener(v -> viewModel.onGoogleLoginClicked());

        // Guest Login Button
        binding.btnGuestLogin.setOnClickListener(v -> viewModel.onGuestLoginClicked());

        // Register Link
        binding.tvRegisterPrompt.setOnClickListener(v -> viewModel.onRegisterClicked());
    }

    /**
     * Subscribes to ViewModel LiveData streams.
     */
    private void observeViewModel() {
        // Observe Mobile Validation Error
        viewModel.getMobileError().observe(this, errorMsg -> {
            if (errorMsg != null) {
                binding.tvMobileError.setText(errorMsg);
                binding.tvMobileError.setVisibility(View.VISIBLE);
            } else {
                binding.tvMobileError.setVisibility(View.GONE);
            }
        });

        // Observe Password Validation Error
        viewModel.getPasswordError().observe(this, errorMsg -> {
            if (errorMsg != null) {
                binding.tvPasswordError.setText(errorMsg);
                binding.tvPasswordError.setVisibility(View.VISIBLE);
            } else {
                binding.tvPasswordError.setVisibility(View.GONE);
            }
        });

        // Observe Authentication Request State
        viewModel.getAuthState().observe(this, authState -> {
            if (authState == null) return;

            switch (authState.getStatus()) {
                case LOADING:
                    setLoadingState(true);
                    break;

                case SUCCESS:
                    setLoadingState(false);
                    Toast.makeText(this, "Login Successful! Welcome, " + authState.getData().getName(), Toast.LENGTH_SHORT).show();
                    android.content.Intent homeIntent = new android.content.Intent(LoginActivity.this, com.smarttour360.customer.ui.home.CustomerHomeActivity.class);
                    startActivity(homeIntent);
                    finish();
                    break;

                case ERROR:
                    setLoadingState(false);
                    Snackbar.make(binding.getRoot(), authState.getErrorMessage(), Snackbar.LENGTH_LONG).show();
                    break;

                case IDLE:
                default:
                    setLoadingState(false);
                    break;
            }
        });

        // Observe Navigation Events
        viewModel.getNavigateToRegister().observe(this, navigate -> {
            if (Boolean.TRUE.equals(navigate)) {
                android.content.Intent registerIntent = new android.content.Intent(
                        LoginActivity.this,
                        com.smarttour360.customer.ui.auth.register.CustomerRegisterActivity.class
                );
                startActivity(registerIntent);
                viewModel.onNavigationHandled();
            }
        });

        viewModel.getNavigateToForgotPassword().observe(this, navigate -> {
            if (Boolean.TRUE.equals(navigate)) {
                Toast.makeText(this, "Navigating to: Forgot Password (Planned)", Toast.LENGTH_SHORT).show();
                viewModel.onNavigationHandled();
            }
        });

        viewModel.getNavigateToGoogleAuth().observe(this, navigate -> {
            if (Boolean.TRUE.equals(navigate)) {
                Toast.makeText(this, "Google Sign-In Authentication (Planned)", Toast.LENGTH_SHORT).show();
                viewModel.onNavigationHandled();
            }
        });

        viewModel.getNavigateToGuestHome().observe(this, navigate -> {
            if (Boolean.TRUE.equals(navigate)) {
                Toast.makeText(this, R.string.login_guest_prompt, Toast.LENGTH_LONG).show();
                android.content.Intent guestHomeIntent = new android.content.Intent(LoginActivity.this, com.smarttour360.customer.ui.home.CustomerHomeActivity.class);
                startActivity(guestHomeIntent);
                finish();
                viewModel.onNavigationHandled();
            }
        });
    }

    /**
     * Controls button text and progress spinner visibility during network calls.
     */
    private void setLoadingState(boolean isLoading) {
        if (isLoading) {
            binding.btnLogin.setEnabled(false);
            binding.btnLogin.setText("");
            binding.progressLogin.setVisibility(View.VISIBLE);
        } else {
            binding.btnLogin.setEnabled(true);
            binding.btnLogin.setText(R.string.login_button);
            binding.progressLogin.setVisibility(View.GONE);
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        binding = null; // Prevent memory leaks
    }
}
