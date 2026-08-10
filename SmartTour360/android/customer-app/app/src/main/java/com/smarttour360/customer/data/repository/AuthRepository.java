package com.smarttour360.customer.data.repository;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.smarttour360.customer.data.model.AuthState;
import com.smarttour360.customer.data.model.LoginRequest;
import com.smarttour360.customer.data.model.LoginResponse;
import com.smarttour360.customer.data.model.RegisterRequest;
import com.smarttour360.customer.data.model.RegisterResponse;
import com.smarttour360.customer.data.model.RegisterState;
import com.smarttour360.customer.data.preferences.SessionPreferences;
import com.smarttour360.customer.data.remote.ApiService;
import com.smarttour360.customer.data.remote.RetrofitClient;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Repository layer abstracting authentication and registration data operations.
 */
public class AuthRepository {

    private static final String TAG = "AuthRepository";

    private final ApiService apiService;
    private final SessionPreferences preferences;
    private final boolean isMockMode = true; // Set false once Spring Boot backend is live

    public AuthRepository(Context context) {
        this.apiService = RetrofitClient.getApiService();
        this.preferences = SessionPreferences.getInstance(context);
    }

    /**
     * Executes user login against the backend or mock service.
     *
     * @param mobile   Validated 10-digit mobile number.
     * @param password Validated password string.
     * @return Observable {@link LiveData} of {@link AuthState}.
     */
    public LiveData<AuthState> login(String mobile, String password) {
        MutableLiveData<AuthState> authStateLiveData = new MutableLiveData<>();
        authStateLiveData.setValue(AuthState.loading());

        if (isMockMode) {
            new Handler(Looper.getMainLooper()).postDelayed(() -> {
                Log.d(TAG, "Mock authentication successful for: " + mobile);
                LoginResponse mockResponse = new LoginResponse(
                        "mock_jwt_token_header.payload.signature_smarttour360",
                        "mock_refresh_token_smarttour360",
                        101L,
                        "Smart Traveler",
                        "ROLE_CUSTOMER"
                );
                preferences.saveAuthToken(mockResponse.getToken());
                authStateLiveData.setValue(AuthState.success(mockResponse));
            }, 1200);
            return authStateLiveData;
        }

        LoginRequest request = new LoginRequest(mobile, password);
        apiService.login(request).enqueue(new Callback<LoginResponse>() {
            @Override
            public void onResponse(@NonNull Call<LoginResponse> call, @NonNull Response<LoginResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    LoginResponse body = response.body();
                    preferences.saveAuthToken(body.getToken());
                    authStateLiveData.setValue(AuthState.success(body));
                } else if (response.code() == 401) {
                    authStateLiveData.setValue(AuthState.error("Invalid mobile number or password"));
                } else {
                    authStateLiveData.setValue(AuthState.error("Server error (" + response.code() + "). Please try again."));
                }
            }

            @Override
            public void onFailure(@NonNull Call<LoginResponse> call, @NonNull Throwable t) {
                Log.e(TAG, "Network failure during login: " + t.getMessage());
                authStateLiveData.setValue(AuthState.error("Unable to connect to server. Please check your network."));
            }
        });

        return authStateLiveData;
    }

    /**
     * Registers a new customer account via Spring Boot REST API.
     *
     * @param request {@link RegisterRequest} containing user details.
     * @return Observable {@link LiveData} of {@link RegisterState}.
     */
    public LiveData<RegisterState> register(RegisterRequest request) {
        MutableLiveData<RegisterState> registerStateLiveData = new MutableLiveData<>();
        registerStateLiveData.setValue(RegisterState.loading());

        if (isMockMode) {
            new Handler(Looper.getMainLooper()).postDelayed(() -> {
                Log.d(TAG, "Mock registration successful for: " + request.getFullName());
                RegisterResponse mockResponse = new RegisterResponse(
                        true,
                        "Customer account created successfully",
                        102L
                );
                registerStateLiveData.setValue(RegisterState.success(mockResponse));
            }, 1400);
            return registerStateLiveData;
        }

        apiService.register(request).enqueue(new Callback<RegisterResponse>() {
            @Override
            public void onResponse(@NonNull Call<RegisterResponse> call, @NonNull Response<RegisterResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    registerStateLiveData.setValue(RegisterState.success(response.body()));
                } else if (response.code() == 409) {
                    registerStateLiveData.setValue(RegisterState.error("Mobile number or email already registered"));
                } else {
                    registerStateLiveData.setValue(RegisterState.error("Registration error (" + response.code() + "). Please retry."));
                }
            }

            @Override
            public void onFailure(@NonNull Call<RegisterResponse> call, @NonNull Throwable t) {
                Log.e(TAG, "Network failure during registration: " + t.getMessage());
                registerStateLiveData.setValue(RegisterState.error("Unable to connect to server. Please check your network."));
            }
        });

        return registerStateLiveData;
    }

    /**
     * Configures guest session preferences.
     */
    public void setupGuestSession() {
        preferences.saveAuthToken("GUEST_SESSION_UNAUTHENTICATED");
    }
}
