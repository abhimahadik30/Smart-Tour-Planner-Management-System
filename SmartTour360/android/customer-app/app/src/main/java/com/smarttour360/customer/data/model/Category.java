package com.smarttour360.customer.data.model;

import com.google.gson.annotations.SerializedName;

/**
 * Model representing a travel category (Adventure, Beach, Hill Stations, etc.).
 */
public class Category {

    @SerializedName("id")
    private final String id;

    @SerializedName("name")
    private final String name;

    private final int iconResId;
    private final int accentColorResId;
    private final int backgroundColorResId;

    public Category(String id,
                    String name,
                    int iconResId,
                    int accentColorResId,
                    int backgroundColorResId) {
        this.id = id;
        this.name = name;
        this.iconResId = iconResId;
        this.accentColorResId = accentColorResId;
        this.backgroundColorResId = backgroundColorResId;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public int getIconResId() { return iconResId; }
    public int getAccentColorResId() { return accentColorResId; }
    public int getBackgroundColorResId() { return backgroundColorResId; }
}
