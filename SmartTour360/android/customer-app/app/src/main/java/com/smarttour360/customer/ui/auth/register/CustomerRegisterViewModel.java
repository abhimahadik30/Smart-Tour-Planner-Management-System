package com.smarttour360.customer.ui.auth.register;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;

import com.smarttour360.customer.core.validation.RegistrationValidator;
import com.smarttour360.customer.data.model.RegisterRequest;
import com.smarttour360.customer.data.model.RegisterState;
import com.smarttour360.customer.data.repository.AuthRepository;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/**
 * Architectural ViewModel managing registration validation, state, and network communication.
 */
public class CustomerRegisterViewModel extends AndroidViewModel {

    private final AuthRepository authRepository;

    private final MutableLiveData<String> fullNameError = new MutableLiveData<>();
    private final MutableLiveData<String> mobileError = new MutableLiveData<>();
    private final MutableLiveData<String> emailError = new MutableLiveData<>();
    private final MutableLiveData<String> passwordError = new MutableLiveData<>();
    private final MutableLiveData<String> confirmPasswordError = new MutableLiveData<>();
    private final MutableLiveData<String> dobError = new MutableLiveData<>();
    private final MutableLiveData<String> termsError = new MutableLiveData<>();

    private final MutableLiveData<String> displayDob = new MutableLiveData<>();
    private String apiFormattedDob = ""; // Format: YYYY-MM-DD

    private final MediatorLiveData<RegisterState> registerState = new MediatorLiveData<>();
    private final MutableLiveData<Boolean> navigateToLogin = new MutableLiveData<>();
    private final MutableLiveData<Boolean> navigateToGoogleAuth = new MutableLiveData<>();

    public CustomerRegisterViewModel(@NonNull Application application) {
        super(application);
        this.authRepository = new AuthRepository(application);
        this.registerState.setValue(RegisterState.idle());
    }

    public LiveData<String> getFullNameError() { return fullNameError; }
    public LiveData<String> getMobileError() { return mobileError; }
    public LiveData<String> getEmailError() { return emailError; }
    public LiveData<String> getPasswordError() { return passwordError; }
    public LiveData<String> getConfirmPasswordError() { return confirmPasswordError; }
    public LiveData<String> getDobError() { return dobError; }
    public LiveData<String> getTermsError() { return termsError; }
    public LiveData<String> getDisplayDob() { return displayDob; }
    public LiveData<RegisterState> getRegisterState() { return registerState; }
    public LiveData<Boolean> getNavigateToLogin() { return navigateToLogin; }
    public LiveData<Boolean> getNavigateToGoogleAuth() { return navigateToGoogleAuth; }

    /**
     * Updates selected date of birth from Material DatePicker.
     *
     * @param epochMillis Epoch timestamp in milliseconds.
     */
    public void setDateOfBirth(long epochMillis) {
        Date date = new Date(epochMillis);
        SimpleDateFormat displayFormat = new SimpleDateFormat("dd / MM / yyyy", Locale.getDefault());
        SimpleDateFormat apiFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());

        displayDob.setValue(displayFormat.format(date));
        apiFormattedDob = apiFormat.format(date);
        dobError.setValue(null);
    }

    /**
     * Validates registration form inputs and triggers registration via AuthRepository.
     */
    public void register(String fullName,
                         String mobile,
                         String email,
                         String password,
                         String confirmPassword,
                         boolean isTermsAccepted) {
        boolean isValid = true;

        if (fullName == null || fullName.trim().isEmpty()) {
            fullNameError.setValue("Please enter your full name");
            isValid = false;
        } else if (!RegistrationValidator.isValidFullName(fullName)) {
            fullNameError.setValue("Please enter a valid full name (letters only)");
            isValid = false;
        } else {
            fullNameError.setValue(null);
        }

        if (mobile == null || mobile.trim().isEmpty()) {
            mobileError.setValue("Please enter your mobile number");
            isValid = false;
        } else if (!RegistrationValidator.isValidMobile(mobile)) {
            mobileError.setValue("Please enter a valid 10-digit mobile number");
            isValid = false;
        } else {
            mobileError.setValue(null);
        }

        if (email != null && !email.trim().isEmpty() && !RegistrationValidator.isValidEmail(email)) {
            emailError.setValue("Please enter a valid email address");
            isValid = false;
        } else {
            emailError.setValue(null);
        }

        if (password == null || password.trim().isEmpty()) {
            passwordError.setValue("Please enter your password");
            isValid = false;
        } else if (!RegistrationValidator.isValidPassword(password)) {
            passwordError.setValue("Password must be at least 6 characters");
            isValid = false;
        } else {
            passwordError.setValue(null);
        }

        if (confirmPassword == null || confirmPassword.trim().isEmpty()) {
            confirmPasswordError.setValue("Please confirm your password");
            isValid = false;
        } else if (!RegistrationValidator.doPasswordsMatch(password, confirmPassword)) {
            confirmPasswordError.setValue("Passwords do not match");
            isValid = false;
        } else {
            confirmPasswordError.setValue(null);
        }

        if (apiFormattedDob.isEmpty()) {
            dobError.setValue("Please select your date of birth");
            isValid = false;
        } else {
            dobError.setValue(null);
        }

        if (!isTermsAccepted) {
            termsError.setValue("Please accept the Terms & Conditions to continue");
            isValid = false;
        } else {
            termsError.setValue(null);
        }

        if (isValid) {
            RegisterRequest request = new RegisterRequest(
                    fullName.trim(),
                    mobile.trim(),
                    email != null ? email.trim() : "",
                    password,
                    apiFormattedDob
            );

            LiveData<RegisterState> repositorySource = authRepository.register(request);
            registerState.addSource(repositorySource, state -> {
                registerState.setValue(state);
                if (state.getStatus() != RegisterState.Status.LOADING) {
                    registerState.removeSource(repositorySource);
                }
            });
        }
    }

    public void clearFullNameError() { if (fullNameError.getValue() != null) fullNameError.setValue(null); }
    public void clearMobileError() { if (mobileError.getValue() != null) mobileError.setValue(null); }
    public void clearEmailError() { if (emailError.getValue() != null) emailError.setValue(null); }
    public void clearPasswordError() { if (passwordError.getValue() != null) passwordError.setValue(null); }
    public void clearConfirmPasswordError() { if (confirmPasswordError.getValue() != null) confirmPasswordError.setValue(null); }
    public void clearTermsError() { if (termsError.getValue() != null) termsError.setValue(null); }

    public void onLoginClicked() { navigateToLogin.setValue(true); }
    public void onGoogleRegisterClicked() { navigateToGoogleAuth.setValue(true); }

    public void onNavigationHandled() {
        navigateToLogin.setValue(false);
        navigateToGoogleAuth.setValue(false);
    }
}
