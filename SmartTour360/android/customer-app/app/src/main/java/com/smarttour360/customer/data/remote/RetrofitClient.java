package com.smarttour360.customer.data.remote;

import java.util.concurrent.TimeUnit;

import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/**
 * Thread-safe Retrofit client singleton configured for the SmartTour360 backend.
 */
public class RetrofitClient {

    // Default base URL for Android Emulator pointing to local Spring Boot (port 8080)
    private static final String BASE_URL = "http://10.0.2.2:8080/";

    private static volatile Retrofit retrofitInstance;

    private RetrofitClient() {
        // Private constructor to enforce singleton
    }

    public static Retrofit getClient() {
        if (retrofitInstance == null) {
            synchronized (RetrofitClient.class) {
                if (retrofitInstance == null) {
                    HttpLoggingInterceptor loggingInterceptor = new HttpLoggingInterceptor();
                    loggingInterceptor.setLevel(HttpLoggingInterceptor.Level.BODY);

                    OkHttpClient okHttpClient = new OkHttpClient.Builder()
                            .addInterceptor(loggingInterceptor)
                            .connectTimeout(30, TimeUnit.SECONDS)
                            .readTimeout(30, TimeUnit.SECONDS)
                            .writeTimeout(30, TimeUnit.SECONDS)
                            .build();

                    retrofitInstance = new Retrofit.Builder()
                            .baseUrl(BASE_URL)
                            .client(okHttpClient)
                            .addConverterFactory(GsonConverterFactory.create())
                            .build();
                }
            }
        }
        return retrofitInstance;
    }

    public static ApiService getApiService() {
        return getClient().create(ApiService.class);
    }
}
