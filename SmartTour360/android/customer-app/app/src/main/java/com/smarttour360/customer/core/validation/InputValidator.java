package com.smarttour360.customer.core.validation;

import android.text.TextUtils;

import java.util.regex.Pattern;

/**
 * Validation utility for user input verification across SmartTour360.
 */
public final class InputValidator {

    // Standard 10-digit mobile number pattern (starts with 6, 7, 8, 9 for Indian telecommunication)
    private static final Pattern MOBILE_PATTERN = Pattern.compile("^[6-9]\\d{9}$");

    private InputValidator() {
        // Private constructor to prevent instantiation
    }

    /**
     * Validates whether the mobile number is a valid 10-digit phone number.
     *
     * @param mobile Input mobile string.
     * @return true if valid, false otherwise.
     */
    public static boolean isValidMobile(String mobile) {
        if (TextUtils.isEmpty(mobile)) {
            return false;
        }
        String cleanMobile = mobile.trim();
        return cleanMobile.length() == 10 && MOBILE_PATTERN.matcher(cleanMobile).matches();
    }

    /**
     * Validates whether the password meets minimum security length requirements.
     *
     * @param password Input password string.
     * @return true if valid, false otherwise.
     */
    public static boolean isValidPassword(String password) {
        return !TextUtils.isEmpty(password) && password.trim().length() >= 6;
    }
}
