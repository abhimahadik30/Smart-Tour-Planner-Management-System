package com.smarttour360.customer.data.model;

import com.google.gson.annotations.SerializedName;

/**
 * Model representing a trending destination in SmartTour360.
 */
public class Destination {

    @SerializedName("id")
    private final String id;

    @SerializedName("name")
    private final String name;

    @SerializedName("location")
    private final String location;

    @SerializedName("rating")
    private final double rating;

    @SerializedName("reviewCount")
    private final int reviewCount;

    @SerializedName("imageUrl")
    private final String imageUrl;

    private final int drawableResId;

    public Destination(String id,
                       String name,
                       String location,
                       double rating,
                       int reviewCount,
                       String imageUrl,
                       int drawableResId) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.rating = rating;
        this.reviewCount = reviewCount;
        this.imageUrl = imageUrl;
        this.drawableResId = drawableResId;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getLocation() { return location; }
    public double getRating() { return rating; }
    public int getReviewCount() { return reviewCount; }
    public String getImageUrl() { return imageUrl; }
    public int getDrawableResId() { return drawableResId; }

    public String getFormattedRating() {
        return String.format(java.util.Locale.US, "%.1f (%d)", rating, reviewCount);
    }
}
