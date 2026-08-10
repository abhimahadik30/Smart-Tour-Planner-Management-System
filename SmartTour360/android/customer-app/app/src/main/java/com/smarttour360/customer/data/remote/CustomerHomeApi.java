package com.smarttour360.customer.data.remote;

import com.smarttour360.customer.data.model.Category;
import com.smarttour360.customer.data.model.Destination;
import com.smarttour360.customer.data.model.Promotion;
import com.smarttour360.customer.data.model.TourPackage;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;

/**
 * Retrofit REST endpoints for Customer Home Dashboard data.
 */
public interface CustomerHomeApi {

    @GET("api/promotions")
    Call<List<Promotion>> getPromotions();

    @GET("api/destinations/trending")
    Call<List<Destination>> getTopDestinations();

    @GET("api/categories")
    Call<List<Category>> getCategories();

    @GET("api/packages/recommended")
    Call<List<TourPackage>> getRecommendedTours();
}
