package com.smarttour360.customer.ui.onboarding;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.smarttour360.customer.databinding.ItemOnboardingBinding;
import com.smarttour360.customer.model.OnboardingItem;

import java.util.ArrayList;
import java.util.List;

/**
 * Reusable ViewPager2 adapter for rendering the SmartTour360 Onboarding presentation slides.
 */
public class OnboardingAdapter extends RecyclerView.Adapter<OnboardingAdapter.OnboardingViewHolder> {

    private final List<OnboardingItem> items = new ArrayList<>();

    public void submitList(List<OnboardingItem> newItems) {
        this.items.clear();
        if (newItems != null) {
            this.items.addAll(newItems);
        }
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public OnboardingViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemOnboardingBinding binding = ItemOnboardingBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
        return new OnboardingViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull OnboardingViewHolder holder, int position) {
        holder.bind(items.get(position));
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    /**
     * ViewHolder caching references via ViewBinding.
     */
    static class OnboardingViewHolder extends RecyclerView.ViewHolder {

        private final ItemOnboardingBinding binding;

        public OnboardingViewHolder(@NonNull ItemOnboardingBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        public void bind(OnboardingItem item) {
            binding.tvOnboardingTitle.setText(item.getTitleResId());
            binding.tvOnboardingDescription.setText(item.getDescriptionResId());
            binding.ivOnboardingImage.setImageResource(item.getImageResId());
        }
    }
}
