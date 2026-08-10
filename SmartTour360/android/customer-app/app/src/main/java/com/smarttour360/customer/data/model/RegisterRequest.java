package com.smarttour360.customer.data.model;

import com.google.gson.annotations.SerializedName;

/**
 * Data Transfer Object (DTO) for Customer Account Registration request.
 * Prepared for Spring Boot REST API: {@code POST /api/auth/register}
 */
public class RegisterRequest {

    @SerializedName("fullName")
    private final String fullName;

    @SerializedName("mobileNumber")
    private final String mobileNumber;

    @SerializedName("email")
    private final String email;

    @SerializedName("password")
    private final String password;

    @SerializedName("dateOfBirth")
    private final String dateOfBirth;

    @SerializedName("role")
    private final String role;

    public RegisterRequest(String fullName,
                           String mobileNumber,
                           String email,
                           String password,
                           String dateOfBirth) {
        this.fullName = fullName;
        this.mobileNumber = mobileNumber;
        this.email = email;
        this.password = password;
        this.dateOfBirth = dateOfBirth;
        this.role = "CUSTOMER"; // Server-enforced customer role
    }

    public String getFullName() {
        return fullName;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public String getDateOfBirth() {
        return dateOfBirth;
    }

    public String getRole() {
        return role;
    }
}
