package com.smarttour360.customer.model;

import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;

/**
 * Encapsulates presentation data, icons, illustrations, and theme colors
 * for an individual role card in the Role Selection screen.
 */
public class RoleItem {

    private final RoleType roleType;

    @StringRes
    private final int titleResId;

    @StringRes
    private final int descriptionResId;

    @DrawableRes
    private final int imageResId;

    @DrawableRes
    private final int iconResId;

    @ColorRes
    private final int accentColorResId;

    @ColorRes
    private final int backgroundColorResId;

    @ColorRes
    private final int borderColorResId;

    public RoleItem(RoleType roleType,
                    @StringRes int titleResId,
                    @StringRes int descriptionResId,
                    @DrawableRes int imageResId,
                    @DrawableRes int iconResId,
                    @ColorRes int accentColorResId,
                    @ColorRes int backgroundColorResId,
                    @ColorRes int borderColorResId) {
        this.roleType = roleType;
        this.titleResId = titleResId;
        this.descriptionResId = descriptionResId;
        this.imageResId = imageResId;
        this.iconResId = iconResId;
        this.accentColorResId = accentColorResId;
        this.backgroundColorResId = backgroundColorResId;
        this.borderColorResId = borderColorResId;
    }

    public RoleType getRoleType() {
        return roleType;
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

    @DrawableRes
    public int getIconResId() {
        return iconResId;
    }

    @ColorRes
    public int getAccentColorResId() {
        return accentColorResId;
    }

    @ColorRes
    public int getBackgroundColorResId() {
        return backgroundColorResId;
    }

    @ColorRes
    public int getBorderColorResId() {
        return borderColorResId;
    }
}
