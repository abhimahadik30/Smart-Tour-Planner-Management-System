package com.smarttour360.customer.data.repository;

import android.content.Context;
import android.content.SharedPreferences;

import java.util.HashSet;
import java.util.Set;

/**
 * Repository managing user wishlist state.
 */
public class WishlistRepository {

    private static final String PREF_NAME = "smarttour360_wishlist";
    private static final String KEY_WISHLIST = "key_wishlist_ids";

    private static volatile WishlistRepository instance;
    private final SharedPreferences preferences;
    private final Set<String> wishlistedIds;

    private WishlistRepository(Context context) {
        this.preferences = context.getApplicationContext()
                .getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        this.wishlistedIds = new HashSet<>(preferences.getStringSet(KEY_WISHLIST, new HashSet<>()));
    }

    public static WishlistRepository getInstance(Context context) {
        if (instance == null) {
            synchronized (WishlistRepository.class) {
                if (instance == null) {
                    instance = new WishlistRepository(context);
                }
            }
        }
        return instance;
    }

    public boolean isWishlisted(String packageId) {
        return wishlistedIds.contains(packageId);
    }

    public boolean toggleWishlist(String packageId) {
        boolean newState;
        if (wishlistedIds.contains(packageId)) {
            wishlistedIds.remove(packageId);
            newState = false;
        } else {
            wishlistedIds.add(packageId);
            newState = true;
        }
        preferences.edit().putStringSet(KEY_WISHLIST, new HashSet<>(wishlistedIds)).apply();
        return newState;
    }
}
