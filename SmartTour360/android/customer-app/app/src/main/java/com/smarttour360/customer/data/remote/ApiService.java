package com.smarttour360.customer.data.remote;

import com.smarttour360.customer.data.model.LoginRequest;
import com.smarttour360.customer.data.model.LoginResponse;
import com.smarttour360.customer.data.model.RegisterRequest;
import com.smarttour360.customer.data.model.RegisterResponse;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

/**
 * Retrofit REST API interface for SmartTour360 Central Spring Boot backend.
 */
public interface ApiService {

    /**
     * Authenticates user credentials against the Spring Boot Security JWT endpoint.
     *
     * @param request {@link LoginRequest} containing mobile number and password.
     * @return {@link Call} emitting {@link LoginResponse}.
     */
    @POST("api/auth/login")
    Call<LoginResponse> login(@Body LoginRequest request);

    /**
     * Creates a new customer account on the Spring Boot backend.
     *
     * @param request {@link RegisterRequest} containing user profile and credentials.
     * @return {@link Call} emitting {@link RegisterResponse}.
     */
    @POST("api/auth/register")
    Call<RegisterResponse> register(@Body RegisterRequest request);
}
