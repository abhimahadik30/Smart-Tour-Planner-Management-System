package com.smarttour360.customer.ui.home;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.smarttour360.customer.data.model.Category;
import com.smarttour360.customer.data.model.Destination;
import com.smarttour360.customer.data.model.Promotion;
import com.smarttour360.customer.data.model.TourPackage;
import com.smarttour360.customer.data.repository.CustomerHomeRepository;
import com.smarttour360.customer.utils.SessionManager;

import java.util.List;

/**
 * ViewModel managing data streams and user actions for Customer Home Dashboard.
 */
public class CustomerHomeViewModel extends AndroidViewModel {

    private final CustomerHomeRepository repository;
    private final SessionManager sessionManager;

    private final MutableLiveData<String> userGreeting = new MutableLiveData<>();
    private final MutableLiveData<Boolean> isLoading = new MutableLiveData<>(false);
    private final MutableLiveData<String> toastMessage = new MutableLiveData<>();

    private LiveData<List<Promotion>> promotions;
    private LiveData<List<Destination>> topDestinations;
    private LiveData<List<Category>> categories;
    private LiveData<List<TourPackage>> recommendedTours;

    public CustomerHomeViewModel(@NonNull Application application) {
        super(application);
        this.repository = new CustomerHomeRepository(application);
        this.sessionManager = SessionManager.getInstance(application);

        loadDashboardData();
    }

    public void loadDashboardData() {
        isLoading.setValue(true);
        userGreeting.setValue(sessionManager.getGreeting());

        promotions = repository.getPromotions();
        topDestinations = repository.getTopDestinations();
        categories = repository.getCategories();
        recommendedTours = repository.getRecommendedTours();

        isLoading.setValue(false);
    }

    public LiveData<String> getUserGreeting() { return userGreeting; }
    public LiveData<Boolean> getIsLoading() { return isLoading; }
    public LiveData<String> getToastMessage() { return toastMessage; }

    public LiveData<List<Promotion>> getPromotions() { return promotions; }
    public LiveData<List<Destination>> getTopDestinations() { return topDestinations; }
    public LiveData<List<Category>> getCategories() { return categories; }
    public LiveData<List<TourPackage>> getRecommendedTours() { return recommendedTours; }

    public void toggleWishlist(TourPackage tour) {
        boolean isAdded = repository.toggleWishlist(tour.getId());
        tour.setWishlisted(isAdded);
        toastMessage.setValue(isAdded ? "Added to Wishlist ❤️" : "Removed from Wishlist");
    }

    public void onToastHandled() {
        toastMessage.setValue(null);
    }
}
