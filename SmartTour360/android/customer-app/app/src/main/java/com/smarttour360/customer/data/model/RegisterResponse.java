package com.smarttour360.customer.data.model;

import com.google.gson.annotations.SerializedName;

/**
 * Data Transfer Object (DTO) for Spring Boot Registration response.
 */
public class RegisterResponse {

    @SerializedName("success")
    private boolean success;

    @SerializedName("message")
    private String message;

    @SerializedName("userId")
    private Long userId;

    public RegisterResponse() {
    }

    public RegisterResponse(boolean success, String message, Long userId) {
        this.success = success;
        this.message = message;
        this.userId = userId;
    }

    public boolean isSuccess() {
        return success;
    }

    public String getMessage() {
        return message;
    }

    public Long getUserId() {
        return userId;
    }
}
