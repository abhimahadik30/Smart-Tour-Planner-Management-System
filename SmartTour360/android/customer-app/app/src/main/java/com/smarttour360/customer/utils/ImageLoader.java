package com.smarttour360.customer.utils;

import android.content.Context;
import android.widget.ImageView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.smarttour360.customer.R;

/**
 * Image loading helper utilizing Glide with disk caching, smooth transitions, and fallback drawables.
 */
public final class ImageLoader {

    private ImageLoader() {}

    /**
     * Loads a remote URL or fallback drawable resource into an ImageView.
     */
    public static void load(Context context, String imageUrl, int fallbackDrawableRes, ImageView target) {
        if (context == null || target == null) return;

        if (imageUrl != null && !imageUrl.trim().isEmpty() && imageUrl.startsWith("http")) {
            Glide.with(context)
                    .load(imageUrl)
                    .placeholder(fallbackDrawableRes != 0 ? fallbackDrawableRes : R.drawable.bg_login_hero)
                    .error(fallbackDrawableRes != 0 ? fallbackDrawableRes : R.drawable.bg_login_hero)
                    .diskCacheStrategy(DiskCacheStrategy.ALL)
                    .centerCrop()
                    .into(target);
        } else if (fallbackDrawableRes != 0) {
            Glide.with(context)
                    .load(fallbackDrawableRes)
                    .centerCrop()
                    .into(target);
        }
    }
}
