package com.smarttour360.customer.model;

import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;

/**
 * Encapsulates immutable UI presentation data for a single Onboarding page
 * in the SmartTour360 Customer Application.
 */
public class OnboardingItem {

    @StringRes
    private final int titleResId;

    @StringRes
    private final int descriptionResId;

    @DrawableRes
    private final int imageResId;

    private final int pageIndex;

    public OnboardingItem(@StringRes int titleResId,
                          @StringRes int descriptionResId,
                          @DrawableRes int imageResId,
                          int pageIndex) {
        this.titleResId = titleResId;
        this.descriptionResId = descriptionResId;
        this.imageResId = imageResId;
        this.pageIndex = pageIndex;
    }

    @StringRes
    public int getTitleResId() {
        return titleResId;
    }

    @StringRes
    public int getDescriptionResId() {
        return descriptionResId;
    }

    @DrawableRes
    public int getImageResId() {
        return imageResId;
    }

    public int getPageIndex() {
        return pageIndex;
    }
}
