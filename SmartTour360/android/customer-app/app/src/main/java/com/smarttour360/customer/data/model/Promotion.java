package com.smarttour360.customer.data.model;

import com.google.gson.annotations.SerializedName;

/**
 * Model representing a promotional hero banner on the Customer Home Dashboard.
 */
public class Promotion {

    @SerializedName("id")
    private final String id;

    @SerializedName("title")
    private final String title;

    @SerializedName("mainTitle")
    private final String mainTitle;

    @SerializedName("subtitle")
    private final String subtitle;

    @SerializedName("imageUrl")
    private final String imageUrl;

    @SerializedName("buttonText")
    private final String buttonText;

    @SerializedName("packageId")
    private final String packageId;

    private final int drawableResId;

    public Promotion(String id,
                     String title,
                     String mainTitle,
                     String subtitle,
                     String imageUrl,
                     int drawableResId,
                     String buttonText,
                     String packageId) {
        this.id = id;
        this.title = title;
        this.mainTitle = mainTitle;
        this.subtitle = subtitle;
        this.imageUrl = imageUrl;
        this.drawableResId = drawableResId;
        this.buttonText = buttonText;
        this.packageId = packageId;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getMainTitle() { return mainTitle; }
    public String getSubtitle() { return subtitle; }
    public String getImageUrl() { return imageUrl; }
    public int getDrawableResId() { return drawableResId; }
    public String getButtonText() { return buttonText; }
    public String getPackageId() { return packageId; }
}
