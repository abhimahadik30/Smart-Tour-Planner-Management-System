package com.smarttour360.customer.data.model;

import com.google.gson.annotations.SerializedName;

/**
 * Model representing a recommended tour package on the Customer Home Dashboard.
 */
public class TourPackage {

    @SerializedName("id")
    private final String id;

    @SerializedName("name")
    private final String name;

    @SerializedName("duration")
    private final String duration;

    @SerializedName("pricePerPerson")
    private final double pricePerPerson;

    @SerializedName("rating")
    private final double rating;

    @SerializedName("reviewCount")
    private final int reviewCount;

    @SerializedName("isBestseller")
    private final boolean isBestseller;

    @SerializedName("isWishlisted")
    private boolean isWishlisted;

    @SerializedName("imageUrl")
    private final String imageUrl;

    private final int drawableResId;

    public TourPackage(String id,
                       String name,
                       String duration,
                       double pricePerPerson,
                       double rating,
                       int reviewCount,
                       boolean isBestseller,
                       boolean isWishlisted,
                       String imageUrl,
                       int drawableResId) {
        this.id = id;
        this.name = name;
        this.duration = duration;
        this.pricePerPerson = pricePerPerson;
        this.rating = rating;
        this.reviewCount = reviewCount;
        this.isBestseller = isBestseller;
        this.isWishlisted = isWishlisted;
        this.imageUrl = imageUrl;
        this.drawableResId = drawableResId;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getDuration() { return duration; }
    public double getPricePerPerson() { return pricePerPerson; }
    public double getRating() { return rating; }
    public int getReviewCount() { return reviewCount; }
    public boolean isBestseller() { return isBestseller; }
    public boolean isWishlisted() { return isWishlisted; }
    public void setWishlisted(boolean wishlisted) { isWishlisted = wishlisted; }
    public String getImageUrl() { return imageUrl; }
    public int getDrawableResId() { return drawableResId; }

    public String getFormattedPrice() {
        return String.format(java.util.Locale.US, "₹%,.0f", pricePerPerson);
    }

    public String getFormattedRating() {
        return String.format(java.util.Locale.US, "%.1f (%d)", rating, reviewCount);
    }
}
