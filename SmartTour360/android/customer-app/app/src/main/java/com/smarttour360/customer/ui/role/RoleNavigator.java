package com.smarttour360.customer.ui.role;

import android.content.Context;
import android.util.Log;
import android.widget.Toast;

import com.smarttour360.customer.model.RoleType;

/**
 * Centralized navigation router responsible for dispatching the user to the appropriate
 * authentication or module destination based on the selected {@link RoleType}.
 *
 * <p>Decoupling navigation through this router allows seamless transitions between internal
 * activities during prototype development or deep-link intents to dedicated client apps.</p>
 */
public class RoleNavigator {

    private static final String TAG = "RoleNavigator";

    /**
     * Dispatches navigation based on the user's chosen role.
     *
     * @param context Calling Android context.
     * @param role    The chosen {@link RoleType}.
     */
    public static void navigateToRole(Context context, RoleType role) {
        if (context == null || role == null) return;

        Log.i(TAG, "Dispatching navigation for Role: " + role.name());

        switch (role) {
            case CUSTOMER:
                android.content.Intent customerIntent = new android.content.Intent(context, com.smarttour360.customer.ui.auth.login.LoginActivity.class);
                context.startActivity(customerIntent);
                break;

            case DRIVER:
                // TODO [Driver Module]: Deep-link or intent to Driver Application
                showNavigationToast(context, "Driver Login Portal");
                break;

            case GUIDE:
                // TODO [Guide Module]: Deep-link or intent to Tour Guide Application
                showNavigationToast(context, "Tour Guide Login Portal");
                break;

            case ADMIN:
                // TODO [Admin Module]: Deep-link or intent to Admin Application
                showNavigationToast(context, "Admin Management Portal");
                break;
        }
    }

    private static void showNavigationToast(Context context, String targetName) {
        Toast.makeText(context, "Navigating to: " + targetName, Toast.LENGTH_SHORT).show();
    }
}
