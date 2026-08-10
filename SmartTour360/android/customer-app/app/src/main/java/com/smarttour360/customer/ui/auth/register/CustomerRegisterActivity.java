package com.smarttour360.customer.ui.auth.register;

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

import com.google.android.material.datepicker.CalendarConstraints;
import com.google.android.material.datepicker.DateValidatorPointBackward;
import com.google.android.material.datepicker.MaterialDatePicker;
import com.google.android.material.snackbar.Snackbar;
import com.smarttour360.customer.R;
import com.smarttour360.customer.data.model.RegisterState;
import com.smarttour360.customer.databinding.ActivityCustomerRegisterBinding;

/**
 * Controller for Customer Account Registration in SmartTour360.
 *
 * <p>Handles input validation, password reveal toggles, Material DatePicker integration,
 * loading indicators, terms agreement, and navigation back to Login.</p>
 */
public class CustomerRegisterActivity extends AppCompatActivity {

    private ActivityCustomerRegisterBinding binding;
    private CustomerRegisterViewModel viewModel;

    private boolean isPasswordVisible = false;
    private boolean isConfirmPasswordVisible = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // 1. Configure edge-to-edge system insets
        configureSystemUi();

        // 2. Initialize ViewBinding
        binding = ActivityCustomerRegisterBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // 3. Initialize ViewModel
        viewModel = new ViewModelProvider(this).get(CustomerRegisterViewModel.class);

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
     * Sets up TextWatchers, DatePicker, and password visibility toggles.
     */
    private void setupInputListeners() {
        // Full Name error cleaner
        binding.etFullName.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                viewModel.clearFullNameError();
            }
            @Override
            public void afterTextChanged(Editable s) {}
        });

        // Mobile Number error cleaner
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

        // Email error cleaner
        binding.etEmail.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                viewModel.clearEmailError();
            }
            @Override
            public void afterTextChanged(Editable s) {}
        });

        // Password error cleaner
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

        // Confirm Password error cleaner
        binding.etConfirmPassword.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                viewModel.clearConfirmPasswordError();
            }
            @Override
            public void afterTextChanged(Editable s) {}
        });

        // Terms Checkbox error cleaner
        binding.cbTerms.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                viewModel.clearTermsError();
            }
        });

        // Password Reveal Toggle
        binding.ivPasswordToggle.setOnClickListener(v -> togglePasswordVisibility());

        // Confirm Password Reveal Toggle
        binding.ivConfirmPasswordToggle.setOnClickListener(v -> toggleConfirmPasswordVisibility());

        // Date of Birth Material DatePicker
        View.OnClickListener datePickerListener = v -> showDatePickerDialog();
        binding.layoutDobContainer.setOnClickListener(datePickerListener);
        binding.ivCalendarPicker.setOnClickListener(datePickerListener);
    }

    private void togglePasswordVisibility() {
        isPasswordVisible = !isPasswordVisible;
        if (isPasswordVisible) {
            binding.etPassword.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);
            binding.ivPasswordToggle.setImageResource(R.drawable.ic_visibility_eye);
        } else {
            binding.etPassword.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
            binding.ivPasswordToggle.setImageResource(R.drawable.ic_visibility_off_eye);
        }
        binding.etPassword.setSelection(binding.etPassword.getText().length());
    }

    private void toggleConfirmPasswordVisibility() {
        isConfirmPasswordVisible = !isConfirmPasswordVisible;
        if (isConfirmPasswordVisible) {
            binding.etConfirmPassword.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);
            binding.ivConfirmPasswordToggle.setImageResource(R.drawable.ic_visibility_eye);
        } else {
            binding.etConfirmPassword.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
            binding.ivConfirmPasswordToggle.setImageResource(R.drawable.ic_visibility_off_eye);
        }
        binding.etConfirmPassword.setSelection(binding.etConfirmPassword.getText().length());
    }

    /**
     * Opens Material DatePicker with constraints disallowing future dates.
     */
    private void showDatePickerDialog() {
        CalendarConstraints constraints = new CalendarConstraints.Builder()
                .setValidator(DateValidatorPointBackward.now())
                .build();

        MaterialDatePicker<Long> datePicker = MaterialDatePicker.Builder.datePicker()
                .setTitleText("Select Date of Birth")
                .setCalendarConstraints(constraints)
                .setTheme(com.google.android.material.R.style.ThemeOverlay_MaterialComponents_MaterialCalendar)
                .build();

        datePicker.addOnPositiveButtonClickListener(selection -> {
            if (selection != null) {
                viewModel.setDateOfBirth(selection);
            }
        });

        datePicker.show(getSupportFragmentManager(), "MATERIAL_DOB_PICKER");
    }

    /**
     * Attaches click handlers for buttons and navigation links.
     */
    private void setupActionListeners() {
        // Back Button
        binding.btnBack.setOnClickListener(v -> finish());

        // Register Button
        binding.btnRegister.setOnClickListener(v -> {
            String fullName = binding.etFullName.getText().toString();
            String mobile = binding.etMobileNumber.getText().toString();
            String email = binding.etEmail.getText().toString();
            String password = binding.etPassword.getText().toString();
            String confirmPassword = binding.etConfirmPassword.getText().toString();
            boolean isTermsAccepted = binding.cbTerms.isChecked();

            viewModel.register(fullName, mobile, email, password, confirmPassword, isTermsAccepted);
        });

        // Google Registration
        binding.btnGoogleRegister.setOnClickListener(v -> viewModel.onGoogleRegisterClicked());

        // Login Link
        binding.tvLoginPrompt.setOnClickListener(v -> viewModel.onLoginClicked());
    }

    /**
     * Subscribes to ViewModel LiveData streams.
     */
    private void observeViewModel() {
        viewModel.getFullNameError().observe(this, errorMsg -> {
            binding.tvFullNameError.setText(errorMsg);
            binding.tvFullNameError.setVisibility(errorMsg != null ? View.VISIBLE : View.GONE);
        });

        viewModel.getMobileError().observe(this, errorMsg -> {
            binding.tvMobileError.setText(errorMsg);
            binding.tvMobileError.setVisibility(errorMsg != null ? View.VISIBLE : View.GONE);
        });

        viewModel.getEmailError().observe(this, errorMsg -> {
            binding.tvEmailError.setText(errorMsg);
            binding.tvEmailError.setVisibility(errorMsg != null ? View.VISIBLE : View.GONE);
        });

        viewModel.getPasswordError().observe(this, errorMsg -> {
            binding.tvPasswordError.setText(errorMsg);
            binding.tvPasswordError.setVisibility(errorMsg != null ? View.VISIBLE : View.GONE);
        });

        viewModel.getConfirmPasswordError().observe(this, errorMsg -> {
            binding.tvConfirmPasswordError.setText(errorMsg);
            binding.tvConfirmPasswordError.setVisibility(errorMsg != null ? View.VISIBLE : View.GONE);
        });

        viewModel.getDobError().observe(this, errorMsg -> {
            binding.tvDobError.setText(errorMsg);
            binding.tvDobError.setVisibility(errorMsg != null ? View.VISIBLE : View.GONE);
        });

        viewModel.getTermsError().observe(this, errorMsg -> {
            binding.tvTermsError.setText(errorMsg);
            binding.tvTermsError.setVisibility(errorMsg != null ? View.VISIBLE : View.GONE);
        });

        // Observe Display Date of Birth
        viewModel.getDisplayDob().observe(this, dobString -> {
            if (dobString != null) {
                binding.tvDobValue.setText(dobString);
            }
        });

        // Observe Registration State
        viewModel.getRegisterState().observe(this, state -> {
            if (state == null) return;

            switch (state.getStatus()) {
                case LOADING:
                    setLoadingState(true);
                    break;

                case SUCCESS:
                    setLoadingState(false);
                    Toast.makeText(this, R.string.registration_success, Toast.LENGTH_LONG).show();
                    finish(); // Return to LoginActivity
                    break;

                case ERROR:
                    setLoadingState(false);
                    Snackbar.make(binding.getRoot(), state.getErrorMessage(), Snackbar.LENGTH_LONG).show();
                    break;

                case IDLE:
                default:
                    setLoadingState(false);
                    break;
            }
        });

        // Observe Navigation Events
        viewModel.getNavigateToLogin().observe(this, navigate -> {
            if (Boolean.TRUE.equals(navigate)) {
                finish(); // Return to LoginActivity
                viewModel.onNavigationHandled();
            }
        });

        viewModel.getNavigateToGoogleAuth().observe(this, navigate -> {
            if (Boolean.TRUE.equals(navigate)) {
                Toast.makeText(this, "Google Sign-In Registration (Planned)", Toast.LENGTH_SHORT).show();
                viewModel.onNavigationHandled();
            }
        });
    }

    private void setLoadingState(boolean isLoading) {
        if (isLoading) {
            binding.btnRegister.setEnabled(false);
            binding.btnRegister.setText("");
            binding.progressRegister.setVisibility(View.VISIBLE);
        } else {
            binding.btnRegister.setEnabled(true);
            binding.btnRegister.setText(R.string.register_button);
            binding.progressRegister.setVisibility(View.GONE);
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        binding = null;
    }
}
