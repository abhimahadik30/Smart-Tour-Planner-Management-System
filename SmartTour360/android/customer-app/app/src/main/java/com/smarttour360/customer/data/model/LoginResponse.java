package com.smarttour360.customer.data.model;

import com.google.gson.annotations.SerializedName;

/**
 * Data Transfer Object (DTO) for Spring Boot JWT Authentication response.
 */
public class LoginResponse {

    @SerializedName("token")
    private String token;

    @SerializedName("refreshToken")
    private String refreshToken;

    @SerializedName("userId")
    private Long userId;

    @SerializedName("name")
    private String name;

    @SerializedName("role")
    private String role;

    @SerializedName("message")
    private String message;

    public LoginResponse() {
    }

    public LoginResponse(String token, String refreshToken, Long userId, String name, String role) {
        this.token = token;
        this.refreshToken = refreshToken;
        this.userId = userId;
        this.name = name;
        this.role = role;
    }

    public String getToken() {
        return token;
    }

    public String getRefreshToken() {
        return refreshToken;
    }

    public Long getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }

    public String getRole() {
        return role;
    }

    public String getMessage() {
        return message;
    }
}
