package com.smarttour360.customer.data.model;

/**
 * Generic state holder for asynchronous registration requests in MVVM.
 */
public class RegisterState {

    public enum Status {
        IDLE,
        LOADING,
        SUCCESS,
        ERROR
    }

    private final Status status;
    private final RegisterResponse data;
    private final String errorMessage;

    private RegisterState(Status status, RegisterResponse data, String errorMessage) {
        this.status = status;
        this.data = data;
        this.errorMessage = errorMessage;
    }

    public static RegisterState idle() {
        return new RegisterState(Status.IDLE, null, null);
    }

    public static RegisterState loading() {
        return new RegisterState(Status.LOADING, null, null);
    }

    public static RegisterState success(RegisterResponse data) {
        return new RegisterState(Status.SUCCESS, data, null);
    }

    public static RegisterState error(String message) {
        return new RegisterState(Status.ERROR, null, message);
    }

    public Status getStatus() {
        return status;
    }

    public RegisterResponse getData() {
        return data;
    }

    public String getErrorMessage() {
        return errorMessage;
    }
}
