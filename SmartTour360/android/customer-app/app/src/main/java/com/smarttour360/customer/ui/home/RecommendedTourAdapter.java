package com.smarttour360.customer.ui.home;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.smarttour360.customer.R;
import com.smarttour360.customer.data.model.TourPackage;
import com.smarttour360.customer.databinding.ItemRecommendedTourBinding;
import com.smarttour360.customer.utils.ImageLoader;

import java.util.ArrayList;
import java.util.List;

public class RecommendedTourAdapter extends RecyclerView.Adapter<RecommendedTourAdapter.TourViewHolder> {

    public interface OnTourClickListener {
        void onTourClick(TourPackage tourPackage);
        void onWishlistClick(TourPackage tourPackage, int position);
    }

    private final List<TourPackage> tours = new ArrayList<>();
    private final OnTourClickListener listener;

    public RecommendedTourAdapter(OnTourClickListener listener) {
        this.listener = listener;
    }

    public void setTours(List<TourPackage> newTours) {
        tours.clear();
        if (newTours != null) {
            tours.addAll(newTours);
        }
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public TourViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemRecommendedTourBinding binding = ItemRecommendedTourBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
        return new TourViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull TourViewHolder holder, int position) {
        holder.bind(tours.get(position), position);
    }

    @Override
    public int getItemCount() {
        return tours.size();
    }

    class TourViewHolder extends RecyclerView.ViewHolder {
        private final ItemRecommendedTourBinding binding;

        TourViewHolder(ItemRecommendedTourBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        void bind(TourPackage tour, int position) {
            binding.tvTourName.setText(tour.getName());
            binding.tvTourDuration.setText(tour.getDuration());
            binding.tvTourPrice.setText(tour.getFormattedPrice());
            binding.tvTourRating.setText(tour.getFormattedRating());

            binding.tvBestsellerBadge.setVisibility(tour.isBestseller() ? View.VISIBLE : View.GONE);

            if (tour.isWishlisted()) {
                binding.ivWishlistHeart.setImageResource(R.drawable.ic_heart_filled);
                binding.ivWishlistHeart.setImageTintList(null);
            } else {
                binding.ivWishlistHeart.setImageResource(R.drawable.ic_heart_outline);
                binding.ivWishlistHeart.setColorFilter(binding.getRoot().getContext().getColor(R.color.colorTextSecondary));
            }

            ImageLoader.load(
                    binding.getRoot().getContext(),
                    tour.getImageUrl(),
                    tour.getDrawableResId(),
                    binding.ivTourImage
            );

            binding.getRoot().setOnClickListener(v -> {
                if (listener != null) listener.onTourClick(tour);
            });

            binding.btnWishlistToggle.setOnClickListener(v -> {
                if (listener != null) listener.onWishlistClick(tour, position);
            });
        }
    }
}
