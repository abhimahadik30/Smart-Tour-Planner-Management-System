package com.smarttour360.customer.ui.home;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.lifecycle.ViewModelProvider;
import androidx.viewpager2.widget.ViewPager2;

import com.smarttour360.customer.R;
import com.smarttour360.customer.data.model.Category;
import com.smarttour360.customer.data.model.Destination;
import com.smarttour360.customer.data.model.Promotion;
import com.smarttour360.customer.data.model.TourPackage;
import com.smarttour360.customer.databinding.ActivityCustomerHomeBinding;

import java.util.List;

/**
 * Controller for Customer Home Dashboard in SmartTour360.
 *
 * <p>Coordinates hero promotion banner carousel, horizontal destination/tour lists,
 * search filters, wishlist updates, and bottom navigation routing.</p>
 */
public class CustomerHomeActivity extends AppCompatActivity implements
        PromotionAdapter.OnPromotionClickListener,
        DestinationAdapter.OnDestinationClickListener,
        CategoryAdapter.OnCategoryClickListener,
        RecommendedTourAdapter.OnTourClickListener {

    private ActivityCustomerHomeBinding binding;
    private CustomerHomeViewModel viewModel;

    private PromotionAdapter promotionAdapter;
    private DestinationAdapter destinationAdapter;
    private CategoryAdapter categoryAdapter;
    private RecommendedTourAdapter recommendedTourAdapter;

    private int totalPromotionsCount = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // 1. Configure system bars
        configureSystemUi();

        // 2. Inflate ViewBinding
        binding = ActivityCustomerHomeBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // 3. Initialize ViewModel
        viewModel = new ViewModelProvider(this).get(CustomerHomeViewModel.class);

        // 4. Setup UI Components
        setupPromotionsCarousel();
        setupDestinationsList();
        setupCategoriesList();
        setupRecommendedToursList();
        setupActionListeners();
        setupBottomNavigation();

        // 5. Observe LiveData
        observeViewModel();
    }

    private void configureSystemUi() {
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
        WindowInsetsControllerCompat insetsController =
                WindowCompat.getInsetsController(getWindow(), getWindow().getDecorView());
        if (insetsController != null) {
            insetsController.setAppearanceLightStatusBars(true);
            insetsController.setAppearanceLightNavigationBars(true);
        }
    }

    private void setupPromotionsCarousel() {
        promotionAdapter = new PromotionAdapter(this);
        binding.viewPagerPromotions.setAdapter(promotionAdapter);

        binding.viewPagerPromotions.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                updatePageIndicators(position);
            }
        });
    }

    private void setupDestinationsList() {
        destinationAdapter = new DestinationAdapter(this);
        binding.rvTopDestinations.setAdapter(destinationAdapter);
    }

    private void setupCategoriesList() {
        categoryAdapter = new CategoryAdapter(this);
        binding.rvPopularCategories.setAdapter(categoryAdapter);
    }

    private void setupRecommendedToursList() {
        recommendedTourAdapter = new RecommendedTourAdapter(this);
        binding.rvRecommendedTours.setAdapter(recommendedTourAdapter);
    }

    private void setupActionListeners() {
        binding.btnMenu.setOnClickListener(v ->
                Toast.makeText(this, "Navigation Drawer (Planned)", Toast.LENGTH_SHORT).show());

        binding.btnNotification.setOnClickListener(v ->
                Toast.makeText(this, "Notifications (Planned)", Toast.LENGTH_SHORT).show());

        binding.btnProfileAvatar.setOnClickListener(v ->
                Toast.makeText(this, "User Profile (Planned)", Toast.LENGTH_SHORT).show());

        binding.cardSearchBar.setOnClickListener(v ->
                Toast.makeText(this, "Explore & Search Destinations", Toast.LENGTH_SHORT).show());

        binding.btnSearchFilter.setOnClickListener(v ->
                Toast.makeText(this, "Filter & Search Preferences", Toast.LENGTH_SHORT).show());

        binding.btnViewAllDestinations.setOnClickListener(v ->
                Toast.makeText(this, "Viewing All Destinations", Toast.LENGTH_SHORT).show());

        binding.btnViewAllRecommended.setOnClickListener(v ->
                Toast.makeText(this, "Viewing All Recommended Tours", Toast.LENGTH_SHORT).show());

        binding.btnBookNowCoupon.setOnClickListener(v ->
                Toast.makeText(this, "Coupon FIRST10 Applied! 10% Discount active.", Toast.LENGTH_SHORT).show());
    }

    private void setupBottomNavigation() {
        binding.bottomNavigation.setSelectedItemId(R.id.nav_home);
        binding.bottomNavigation.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.nav_home) {
                binding.scrollHomeContent.smoothScrollTo(0, 0);
                return true;
            } else if (itemId == R.id.nav_bookings) {
                Toast.makeText(this, "Booking History (Planned)", Toast.LENGTH_SHORT).show();
                return true;
            } else if (itemId == R.id.nav_explore) {
                Toast.makeText(this, "Explore Destinations & Packages (Planned)", Toast.LENGTH_SHORT).show();
                return true;
            } else if (itemId == R.id.nav_wishlist) {
                Toast.makeText(this, "Customer Wishlist (Planned)", Toast.LENGTH_SHORT).show();
                return true;
            } else if (itemId == R.id.nav_profile) {
                Toast.makeText(this, "Customer Profile & Settings (Planned)", Toast.LENGTH_SHORT).show();
                return true;
            }
            return false;
        });
    }

    private void observeViewModel() {
        viewModel.getUserGreeting().observe(this, greeting -> {
            if (greeting != null) binding.tvUserGreeting.setText(greeting);
        });

        viewModel.getPromotions().observe(this, promotions -> {
            if (promotions != null) {
                totalPromotionsCount = promotions.size();
                promotionAdapter.setPromotions(promotions);
                createPageIndicators(totalPromotionsCount);
            }
        });

        viewModel.getTopDestinations().observe(this, destinations -> {
            if (destinations != null) {
                destinationAdapter.setDestinations(destinations);
            }
        });

        viewModel.getCategories().observe(this, categories -> {
            if (categories != null) {
                categoryAdapter.setCategories(categories);
            }
        });

        viewModel.getRecommendedTours().observe(this, tours -> {
            if (tours != null) {
                recommendedTourAdapter.setTours(tours);
            }
        });

        viewModel.getToastMessage().observe(this, message -> {
            if (message != null) {
                Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
                viewModel.onToastHandled();
            }
        });
    }

    private void createPageIndicators(int count) {
        binding.layoutPageIndicator.removeAllViews();
        for (int i = 0; i < count; i++) {
            ImageView dot = new ImageView(this);
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
            );
            params.setMargins(6, 0, 6, 0);
            dot.setLayoutParams(params);
            dot.setImageResource(i == 0 ? R.drawable.bg_dot_active : R.drawable.bg_dot_inactive);
            binding.layoutPageIndicator.addView(dot);
        }
    }

    private void updatePageIndicators(int activePosition) {
        int childCount = binding.layoutPageIndicator.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View child = binding.layoutPageIndicator.getChildAt(i);
            if (child instanceof ImageView) {
                ((ImageView) child).setImageResource(
                        i == activePosition ? R.drawable.bg_dot_active : R.drawable.bg_dot_inactive
                );
            }
        }
    }

    // --- Recycler / Item Click Listeners ---

    @Override
    public void onPromotionClick(Promotion promotion) {
        Toast.makeText(this, "Selected Promotion: " + promotion.getMainTitle(), Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onDestinationClick(Destination destination) {
        Toast.makeText(this, "Explore Destination: " + destination.getName(), Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onCategoryClick(Category category) {
        Toast.makeText(this, "Category: " + category.getName(), Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onTourClick(TourPackage tourPackage) {
        Toast.makeText(this, "Tour Package: " + tourPackage.getName(), Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onWishlistClick(TourPackage tourPackage, int position) {
        viewModel.toggleWishlist(tourPackage);
        recommendedTourAdapter.notifyItemChanged(position);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        binding = null;
    }
}
