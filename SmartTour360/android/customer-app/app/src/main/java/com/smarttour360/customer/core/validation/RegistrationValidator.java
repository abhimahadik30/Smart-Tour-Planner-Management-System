package com.smarttour360.customer.core.validation;

import android.text.TextUtils;
import android.util.Patterns;

import java.util.regex.Pattern;

/**
 * Enterprise validation utility for Customer Registration verification in SmartTour360.
 */
public final class RegistrationValidator {

    private static final Pattern NAME_PATTERN = Pattern.compile("^[a-zA-Z\\s]{2,50}$");
    private static final Pattern MOBILE_PATTERN = Pattern.compile("^[6-9]\\d{9}$");

    private RegistrationValidator() {
        // Private constructor to prevent instantiation
    }

    public static boolean isValidFullName(String name) {
        if (TextUtils.isEmpty(name)) {
            return false;
        }
        return NAME_PATTERN.matcher(name.trim()).matches();
    }

    public static boolean isValidMobile(String mobile) {
        if (TextUtils.isEmpty(mobile)) {
            return false;
        }
        String clean = mobile.trim();
        return clean.length() == 10 && MOBILE_PATTERN.matcher(clean).matches();
    }

    public static boolean isValidEmail(String email) {
        if (TextUtils.isEmpty(email)) {
            return true; // Email is optional
        }
        return Patterns.EMAIL_ADDRESS.matcher(email.trim()).matches();
    }

    public static boolean isValidPassword(String password) {
        return !TextUtils.isEmpty(password) && password.trim().length() >= 6;
    }

    public static boolean doPasswordsMatch(String password, String confirmPassword) {
        if (password == null || confirmPassword == null) {
            return false;
        }
        return password.equals(confirmPassword);
    }

    public static boolean isValidDateOfBirth(String dob) {
        return !TextUtils.isEmpty(dob) && !dob.trim().isEmpty();
    }
}
