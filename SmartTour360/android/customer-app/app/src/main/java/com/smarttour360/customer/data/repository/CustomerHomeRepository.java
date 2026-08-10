package com.smarttour360.customer.data.repository;

import android.content.Context;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.smarttour360.customer.R;
import com.smarttour360.customer.data.model.Category;
import com.smarttour360.customer.data.model.Destination;
import com.smarttour360.customer.data.model.Promotion;
import com.smarttour360.customer.data.model.TourPackage;

import java.util.ArrayList;
import java.util.List;

/**
 * Repository layer managing customer home dashboard data sources.
 */
public class CustomerHomeRepository {

    private final WishlistRepository wishlistRepository;

    public CustomerHomeRepository(Context context) {
        this.wishlistRepository = WishlistRepository.getInstance(context);
    }

    public LiveData<List<Promotion>> getPromotions() {
        MutableLiveData<List<Promotion>> liveData = new MutableLiveData<>();
        List<Promotion> list = new ArrayList<>();
        list.add(new Promotion(
                "promo_goa",
                "Escape to",
                "Goa, India 🏝️",
                "Sun, Sand & Serenity",
                null,
                R.drawable.bg_banner_goa,
                "Explore Now",
                "pkg_goa_01"
        ));
        list.add(new Promotion(
                "promo_kashmir",
                "Discover",
                "Kashmir Valley 🏔️",
                "Heaven on Earth",
                null,
                R.drawable.img_kashmir,
                "Explore Now",
                "pkg_kashmir_01"
        ));
        list.add(new Promotion(
                "promo_manali",
                "Adventure in",
                "Manali Heights 🌲",
                "Snowy Peaks & Treks",
                null,
                R.drawable.img_manali,
                "Explore Now",
                "pkg_himachal_01"
        ));
        liveData.setValue(list);
        return liveData;
    }

    public LiveData<List<Destination>> getTopDestinations() {
        MutableLiveData<List<Destination>> liveData = new MutableLiveData<>();
        List<Destination> list = new ArrayList<>();
        list.add(new Destination("dest_manali", "Manali", "Himachal Pradesh", 4.6, 320, null, R.drawable.img_manali));
        list.add(new Destination("dest_goa", "Goa", "Goa, India", 4.7, 450, null, R.drawable.img_goa));
        list.add(new Destination("dest_agra", "Agra", "Uttar Pradesh", 4.5, 280, null, R.drawable.img_agra));
        list.add(new Destination("dest_ladakh", "Leh Ladakh", "Jammu & Kashmir", 4.8, 310, null, R.drawable.img_ladakh));
        liveData.setValue(list);
        return liveData;
    }

    public LiveData<List<Category>> getCategories() {
        MutableLiveData<List<Category>> liveData = new MutableLiveData<>();
        List<Category> list = new ArrayList<>();
        list.add(new Category("cat_adventure", "Adventure", R.drawable.ic_cat_adventure, R.color.colorSuccess, R.color.colorCardBackground));
        list.add(new Category("cat_beach", "Beach", R.drawable.ic_cat_beach, R.color.colorPrimary, R.color.colorCardBackground));
        list.add(new Category("cat_hill", "Hill Stations", R.drawable.ic_cat_hill, R.color.colorRoleAdmin, R.color.colorCardBackground));
        list.add(new Category("cat_wildlife", "Wildlife", R.drawable.ic_cat_wildlife, R.color.colorRoleGuide, R.color.colorCardBackground));
        list.add(new Category("cat_heritage", "Heritage", R.drawable.ic_cat_heritage, R.color.colorError, R.color.colorCardBackground));
        list.add(new Category("cat_more", "More", R.drawable.ic_cat_more, R.color.colorTextSecondary, R.color.colorCardBackground));
        liveData.setValue(list);
        return liveData;
    }

    public LiveData<List<TourPackage>> getRecommendedTours() {
        MutableLiveData<List<TourPackage>> liveData = new MutableLiveData<>();
        List<TourPackage> list = new ArrayList<>();

        list.add(new TourPackage(
                "pkg_himachal_01",
                "Mesmerizing Himachal",
                "5 Days • 4 Nights",
                12499,
                4.6,
                210,
                true,
                wishlistRepository.isWishlisted("pkg_himachal_01"),
                null,
                R.drawable.img_himachal_lake
        ));

        list.add(new TourPackage(
                "pkg_kashmir_01",
                "Kashmir Paradise",
                "6 Days • 5 Nights",
                18999,
                4.7,
                180,
                false,
                wishlistRepository.isWishlisted("pkg_kashmir_01"),
                null,
                R.drawable.img_kashmir
        ));

        list.add(new TourPackage(
                "pkg_goa_01",
                "Goa Beach Getaway",
                "4 Days • 3 Nights",
                9499,
                4.5,
                150,
                false,
                wishlistRepository.isWishlisted("pkg_goa_01"),
                null,
                R.drawable.img_goa
        ));

        liveData.setValue(list);
        return liveData;
    }

    public boolean toggleWishlist(String packageId) {
        return wishlistRepository.toggleWishlist(packageId);
    }
}
