package com.smarttour360.customer.ui.home;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.smarttour360.customer.data.model.Destination;
import com.smarttour360.customer.databinding.ItemDestinationBinding;
import com.smarttour360.customer.utils.ImageLoader;

import java.util.ArrayList;
import java.util.List;

public class DestinationAdapter extends RecyclerView.Adapter<DestinationAdapter.DestinationViewHolder> {

    public interface OnDestinationClickListener {
        void onDestinationClick(Destination destination);
    }

    private final List<Destination> destinations = new ArrayList<>();
    private final OnDestinationClickListener listener;

    public DestinationAdapter(OnDestinationClickListener listener) {
        this.listener = listener;
    }

    public void setDestinations(List<Destination> newDestinations) {
        destinations.clear();
        if (newDestinations != null) {
            destinations.addAll(newDestinations);
        }
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public DestinationViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemDestinationBinding binding = ItemDestinationBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
        return new DestinationViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull DestinationViewHolder holder, int position) {
        holder.bind(destinations.get(position));
    }

    @Override
    public int getItemCount() {
        return destinations.size();
    }

    class DestinationViewHolder extends RecyclerView.ViewHolder {
        private final ItemDestinationBinding binding;

        DestinationViewHolder(ItemDestinationBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        void bind(Destination destination) {
            binding.tvDestinationName.setText(destination.getName());
            binding.tvDestinationLocation.setText(destination.getLocation());
            binding.tvDestinationRating.setText(destination.getFormattedRating());

            ImageLoader.load(
                    binding.getRoot().getContext(),
                    destination.getImageUrl(),
                    destination.getDrawableResId(),
                    binding.ivDestinationImage
            );

            binding.getRoot().setOnClickListener(v -> {
                if (listener != null) listener.onDestinationClick(destination);
            });
        }
    }
}
