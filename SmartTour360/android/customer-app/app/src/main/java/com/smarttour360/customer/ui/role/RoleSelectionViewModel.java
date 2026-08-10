package com.smarttour360.customer.ui.role;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.smarttour360.customer.R;
import com.smarttour360.customer.data.preferences.SessionPreferences;
import com.smarttour360.customer.model.RoleItem;
import com.smarttour360.customer.model.RoleType;

import java.util.ArrayList;
import java.util.List;

/**
 * Architectural ViewModel managing data-driven role items and selection state
 * for the SmartTour360 Role Selection screen.
 */
public class RoleSelectionViewModel extends AndroidViewModel {

    private final SessionPreferences preferences;
    private final MutableLiveData<List<RoleItem>> roleItems = new MutableLiveData<>();
    private final MutableLiveData<RoleType> selectedRoleEvent = new MutableLiveData<>();

    public RoleSelectionViewModel(@NonNull Application application) {
        super(application);
        this.preferences = SessionPreferences.getInstance(application);
        loadRoleData();
    }

    /**
     * Initializes the 4 supported role cards with their respective theme tokens,
     * vector icons, character illustrations, and copy.
     */
    private void loadRoleData() {
        List<RoleItem> items = new ArrayList<>();

        // 1. Customer Role Card (Blue Accent)
        items.add(new RoleItem(
                RoleType.CUSTOMER,
                R.string.role_customer_title,
                R.string.role_customer_description,
                R.drawable.role_customer,
                R.drawable.ic_customer,
                R.color.colorRoleCustomer,
                R.color.colorRoleCustomerLight,
                R.color.colorRoleCustomerBorder
        ));

        // 2. Driver Role Card (Green Accent)
        items.add(new RoleItem(
                RoleType.DRIVER,
                R.string.role_driver_title,
                R.string.role_driver_description,
                R.drawable.role_driver,
                R.drawable.ic_driver,
                R.color.colorRoleDriver,
                R.color.colorRoleDriverLight,
                R.color.colorRoleDriverBorder
        ));

        // 3. Tour Guide Role Card (Orange Accent)
        items.add(new RoleItem(
                RoleType.GUIDE,
                R.string.role_guide_title,
                R.string.role_guide_description,
                R.drawable.role_guide,
                R.drawable.ic_tour_guide,
                R.color.colorRoleGuide,
                R.color.colorRoleGuideLight,
                R.color.colorRoleGuideBorder
        ));

        // 4. Admin Role Card (Purple Accent)
        items.add(new RoleItem(
                RoleType.ADMIN,
                R.string.role_admin_title,
                R.string.role_admin_description,
                R.drawable.role_admin,
                R.drawable.ic_admin,
                R.color.colorRoleAdmin,
                R.color.colorRoleAdminLight,
                R.color.colorRoleAdminBorder
        ));

        roleItems.setValue(items);
    }

    public LiveData<List<RoleItem>> getRoleItems() {
        return roleItems;
    }

    public LiveData<RoleType> getSelectedRoleEvent() {
        return selectedRoleEvent;
    }

    /**
     * Handles role card selection: saves preference and dispatches event.
     *
     * @param roleItem Selected {@link RoleItem}.
     */
    public void onRoleSelected(RoleItem roleItem) {
        if (roleItem != null && roleItem.getRoleType() != null) {
            RoleType type = roleItem.getRoleType();
            preferences.saveSelectedRole(type);
            selectedRoleEvent.setValue(type);
        }
    }
}
