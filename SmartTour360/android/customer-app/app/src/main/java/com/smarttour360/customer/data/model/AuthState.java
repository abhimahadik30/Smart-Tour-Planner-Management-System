package com.smarttour360.customer.data.model;

/**
 * Generic state holder for asynchronous authentication requests in MVVM.
 */
public class AuthState {

    public enum Status {
        IDLE,
        LOADING,
        SUCCESS,
        ERROR
    }

    private final Status status;
    private final LoginResponse data;
    private final String errorMessage;

    private AuthState(Status status, LoginResponse data, String errorMessage) {
        this.status = status;
        this.data = data;
        this.errorMessage = errorMessage;
    }

    public static AuthState idle() {
        return new AuthState(Status.IDLE, null, null);
    }

    public static AuthState loading() {
        return new AuthState(Status.LOADING, null, null);
    }

    public static AuthState success(LoginResponse data) {
        return new AuthState(Status.SUCCESS, data, null);
    }

    public static AuthState error(String message) {
        return new AuthState(Status.ERROR, null, message);
    }

    public Status getStatus() {
        return status;
    }

    public LoginResponse getData() {
        return data;
    }

    public String getErrorMessage() {
        return errorMessage;
    }
}
