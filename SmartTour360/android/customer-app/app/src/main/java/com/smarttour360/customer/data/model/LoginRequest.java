package com.smarttour360.customer.data.model;

import com.google.gson.annotations.SerializedName;

/**
 * Data Transfer Object (DTO) for Customer Login authentication request.
 * Prepared for Spring Boot REST API: {@code POST /api/auth/login}
 */
public class LoginRequest {

    @SerializedName("mobileNumber")
    private final String mobileNumber;

    @SerializedName("password")
    private final String password;

    public LoginRequest(String mobileNumber, String password) {
        this.mobileNumber = mobileNumber;
        this.password = password;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public String getPassword() {
        return password;
    }
}
