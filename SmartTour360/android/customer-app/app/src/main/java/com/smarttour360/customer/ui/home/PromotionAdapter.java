package com.smarttour360.customer.ui.home;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.smarttour360.customer.data.model.Promotion;
import com.smarttour360.customer.databinding.ItemPromotionBinding;
import com.smarttour360.customer.utils.ImageLoader;

import java.util.ArrayList;
import java.util.List;

public class PromotionAdapter extends RecyclerView.Adapter<PromotionAdapter.PromotionViewHolder> {

    public interface OnPromotionClickListener {
        void onPromotionClick(Promotion promotion);
    }

    private final List<Promotion> promotions = new ArrayList<>();
    private final OnPromotionClickListener listener;

    public PromotionAdapter(OnPromotionClickListener listener) {
        this.listener = listener;
    }

    public void setPromotions(List<Promotion> newPromotions) {
        promotions.clear();
        if (newPromotions != null) {
            promotions.addAll(newPromotions);
        }
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public PromotionViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemPromotionBinding binding = ItemPromotionBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
        return new PromotionViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull PromotionViewHolder holder, int position) {
        holder.bind(promotions.get(position));
    }

    @Override
    public int getItemCount() {
        return promotions.size();
    }

    class PromotionViewHolder extends RecyclerView.ViewHolder {
        private final ItemPromotionBinding binding;

        PromotionViewHolder(ItemPromotionBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        void bind(Promotion promotion) {
            binding.tvPromoPreTitle.setText(promotion.getTitle());
            binding.tvPromoMainTitle.setText(promotion.getMainTitle());
            binding.tvPromoSubtitle.setText(promotion.getSubtitle());
            binding.btnPromoAction.setText(promotion.getButtonText());

            ImageLoader.load(
                    binding.getRoot().getContext(),
                    promotion.getImageUrl(),
                    promotion.getDrawableResId(),
                    binding.ivPromotionBackground
            );

            binding.btnPromoAction.setOnClickListener(v -> {
                if (listener != null) listener.onPromotionClick(promotion);
            });

            binding.getRoot().setOnClickListener(v -> {
                if (listener != null) listener.onPromotionClick(promotion);
            });
        }
    }
}
