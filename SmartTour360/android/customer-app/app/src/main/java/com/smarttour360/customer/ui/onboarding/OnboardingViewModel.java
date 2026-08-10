package com.smarttour360.customer.ui.onboarding;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.smarttour360.customer.R;
import com.smarttour360.customer.data.local.OnboardingPreferences;
import com.smarttour360.customer.model.OnboardingItem;

import java.util.ArrayList;
import java.util.List;

/**
 * Architectural ViewModel managing state, page index tracking, and completion routing
 * for the SmartTour360 Onboarding flow.
 */
public class OnboardingViewModel extends AndroidViewModel {

    private final OnboardingPreferences preferences;
    private final MutableLiveData<List<OnboardingItem>> onboardingItems = new MutableLiveData<>();
    private final MutableLiveData<Integer> currentPageIndex = new MutableLiveData<>(0);
    private final MutableLiveData<Boolean> isLastPage = new MutableLiveData<>(false);
    private final MutableLiveData<Boolean> navigateToLogin = new MutableLiveData<>(false);

    public OnboardingViewModel(@NonNull Application application) {
        super(application);
        this.preferences = OnboardingPreferences.getInstance(application);
        loadOnboardingData();
    }

    /**
     * Initializes the 4 onboarding presentation slides.
     */
    private void loadOnboardingData() {
        List<OnboardingItem> items = new ArrayList<>();

        // Screen 2: Discover Amazing Places
        items.add(new OnboardingItem(
                R.string.onboarding_discover_title,
                R.string.onboarding_discover_description,
                R.drawable.onboarding_discover,
                0
        ));

        // Screen 3: Plan Your Perfect Trip
        items.add(new OnboardingItem(
                R.string.onboarding_plan_title,
                R.string.onboarding_plan_description,
                R.drawable.onboarding_plan,
                1
        ));

        // Screen 4: Explore Expert Guides
        items.add(new OnboardingItem(
                R.string.onboarding_guides_title,
                R.string.onboarding_guides_description,
                R.drawable.onboarding_guides,
                2
        ));

        // Screen 5: Manage Everything Easily
        items.add(new OnboardingItem(
                R.string.onboarding_manage_title,
                R.string.onboarding_manage_description,
                R.drawable.onboarding_manage,
                3
        ));

        onboardingItems.setValue(items);
    }

    public LiveData<List<OnboardingItem>> getOnboardingItems() {
        return onboardingItems;
    }

    public LiveData<Integer> getCurrentPageIndex() {
        return currentPageIndex;
    }

    public LiveData<Boolean> getIsLastPage() {
        return isLastPage;
    }

    public LiveData<Boolean> getNavigateToLogin() {
        return navigateToLogin;
    }

    /**
     * Updates active position and evaluates last page state.
     *
     * @param index 0-based page index.
     */
    public void setCurrentPage(int index) {
        currentPageIndex.setValue(index);
        List<OnboardingItem> items = onboardingItems.getValue();
        if (items != null) {
            isLastPage.setValue(index == items.size() - 1);
        }
    }

    /**
     * Handles "Skip" button click: Marks onboarding as completed and triggers login navigation.
     */
    public void onSkipClicked() {
        completeOnboardingAndNavigate();
    }

    /**
     * Handles "Next" / "Get Started" button click.
     *
     * @return target next page index, or -1 if completed.
     */
    public int onNextClicked() {
        Integer current = currentPageIndex.getValue();
        List<OnboardingItem> items = onboardingItems.getValue();

        if (current == null || items == null) return -1;

        if (current < items.size() - 1) {
            int nextIndex = current + 1;
            setCurrentPage(nextIndex);
            return nextIndex;
        } else {
            completeOnboardingAndNavigate();
            return -1;
        }
    }

    /**
     * Persists onboarding completion in SharedPreferences and dispatches navigation event.
     */
    private void completeOnboardingAndNavigate() {
        preferences.setOnboardingCompleted(true);
        navigateToLogin.setValue(true);
    }
}
