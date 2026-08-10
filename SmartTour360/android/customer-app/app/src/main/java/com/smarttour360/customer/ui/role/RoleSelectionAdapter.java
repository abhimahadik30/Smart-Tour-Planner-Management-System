package com.smarttour360.customer.ui.role;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.smarttour360.customer.databinding.ItemRoleBinding;
import com.smarttour360.customer.model.RoleItem;

import java.util.ArrayList;
import java.util.List;

/**
 * Reusable RecyclerView Adapter for rendering data-driven SmartTour360 role cards.
 */
public class RoleSelectionAdapter extends RecyclerView.Adapter<RoleSelectionAdapter.RoleViewHolder> {

    public interface OnRoleClickListener {
        void onRoleClick(RoleItem roleItem);
    }

    private final List<RoleItem> roleList = new ArrayList<>();
    private final OnRoleClickListener listener;

    public RoleSelectionAdapter(OnRoleClickListener listener) {
        this.listener = listener;
    }

    public void submitList(List<RoleItem> newItems) {
        this.roleList.clear();
        if (newItems != null) {
            this.roleList.addAll(newItems);
        }
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public RoleViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemRoleBinding binding = ItemRoleBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
        return new RoleViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull RoleViewHolder holder, int position) {
        holder.bind(roleList.get(position), listener);
    }

    @Override
    public int getItemCount() {
        return roleList.size();
    }

    /**
     * ViewHolder applying dynamic role theme tokens and click handlers.
     */
    static class RoleViewHolder extends RecyclerView.ViewHolder {

        private final ItemRoleBinding binding;

        public RoleViewHolder(@NonNull ItemRoleBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        public void bind(RoleItem item, OnRoleClickListener listener) {
            Context context = itemView.getContext();

            int accentColor = ContextCompat.getColor(context, item.getAccentColorResId());
            int backgroundColor = ContextCompat.getColor(context, item.getBackgroundColorResId());
            int borderColor = ContextCompat.getColor(context, item.getBorderColorResId());

            // 1. Text & Image Content
            binding.tvRoleTitle.setText(item.getTitleResId());
            binding.tvRoleDescription.setText(item.getDescriptionResId());
            binding.ivRoleImage.setImageResource(item.getImageResId());
            binding.ivRoleIcon.setImageResource(item.getIconResId());

            // 2. Dynamic Theming & Accents
            binding.cardRoleRoot.setCardBackgroundColor(backgroundColor);
            binding.cardRoleRoot.setStrokeColor(borderColor);
            binding.layoutIconBadge.setBackgroundTintList(ColorStateList.valueOf(accentColor));
            binding.tvRoleTitle.setTextColor(accentColor);
            binding.ivRoleArrow.setColorFilter(accentColor);

            // 3. Card-Level Click Target with Ripple Feedback
            binding.cardRoleRoot.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onRoleClick(item);
                }
            });
        }
    }
}
