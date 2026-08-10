package com.smarttour360.customer.ui.auth.login;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;

import com.smarttour360.customer.core.validation.InputValidator;
import com.smarttour360.customer.data.model.AuthState;
import com.smarttour360.customer.data.repository.AuthRepository;

/**
 * Architectural ViewModel managing login validation, UI state, and network authentication.
 */
public class LoginViewModel extends AndroidViewModel {

    private final AuthRepository authRepository;

    private final MutableLiveData<String> mobileError = new MutableLiveData<>();
    private final MutableLiveData<String> passwordError = new MutableLiveData<>();
    private final MediatorLiveData<AuthState> authState = new MediatorLiveData<>();

    private final MutableLiveData<Boolean> navigateToRegister = new MutableLiveData<>();
    private final MutableLiveData<Boolean> navigateToForgotPassword = new MutableLiveData<>();
    private final MutableLiveData<Boolean> navigateToGuestHome = new MutableLiveData<>();
    private final MutableLiveData<Boolean> navigateToGoogleAuth = new MutableLiveData<>();

    public LoginViewModel(@NonNull Application application) {
        super(application);
        this.authRepository = new AuthRepository(application);
        this.authState.setValue(AuthState.idle());
    }

    public LiveData<String> getMobileError() {
        return mobileError;
    }

    public LiveData<String> getPasswordError() {
        return passwordError;
    }

    public LiveData<AuthState> getAuthState() {
        return authState;
    }

    public LiveData<Boolean> getNavigateToRegister() {
        return navigateToRegister;
    }

    public LiveData<Boolean> getNavigateToForgotPassword() {
        return navigateToForgotPassword;
    }

    public LiveData<Boolean> getNavigateToGuestHome() {
        return navigateToGuestHome;
    }

    public LiveData<Boolean> getNavigateToGoogleAuth() {
        return navigateToGoogleAuth;
    }

    /**
     * Validates input fields and executes authentication via AuthRepository.
     *
     * @param mobile   Raw mobile number input.
     * @param password Raw password input.
     */
    public void login(String mobile, String password) {
        boolean isValid = true;

        if (mobile == null || mobile.trim().isEmpty()) {
            mobileError.setValue("Please enter your mobile number");
            isValid = false;
        } else if (!InputValidator.isValidMobile(mobile)) {
            mobileError.setValue("Please enter a valid 10-digit mobile number");
            isValid = false;
        } else {
            mobileError.setValue(null);
        }

        if (password == null || password.trim().isEmpty()) {
            passwordError.setValue("Please enter your password");
            isValid = false;
        } else if (!InputValidator.isValidPassword(password)) {
            passwordError.setValue("Password must be at least 6 characters");
            isValid = false;
        } else {
            passwordError.setValue(null);
        }

        if (isValid) {
            LiveData<AuthState> repositorySource = authRepository.login(mobile.trim(), password);
            authState.addSource(repositorySource, state -> {
                authState.setValue(state);
                if (state.getStatus() != AuthState.Status.LOADING) {
                    authState.removeSource(repositorySource);
                }
            });
        }
    }

    public void clearMobileError() {
        if (mobileError.getValue() != null) {
            mobileError.setValue(null);
        }
    }

    public void clearPasswordError() {
        if (passwordError.getValue() != null) {
            passwordError.setValue(null);
        }
    }

    public void onGuestLoginClicked() {
        authRepository.setupGuestSession();
        navigateToGuestHome.setValue(true);
    }

    public void onGoogleLoginClicked() {
        navigateToGoogleAuth.setValue(true);
    }

    public void onRegisterClicked() {
        navigateToRegister.setValue(true);
    }

    public void onForgotPasswordClicked() {
        navigateToForgotPassword.setValue(true);
    }

    public void onNavigationHandled() {
        navigateToRegister.setValue(false);
        navigateToForgotPassword.setValue(false);
        navigateToGuestHome.setValue(false);
        navigateToGoogleAuth.setValue(false);
    }
}
