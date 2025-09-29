package com.example.smartparkingapp.api;

import android.util.Log;

import com.example.smartparkingapp.utils.Constants;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.util.concurrent.TimeUnit;

import okhttp3.OkHttpClient;
import okhttp3.ResponseBody;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class RetrofitClient {

    private static final String TAG = "RetrofitClient";
    private static volatile Retrofit retrofitInstance = null;

    private RetrofitClient() {
        // Prevent instantiation
    }

    public static Retrofit getInstance() {
        if (retrofitInstance == null) {
            synchronized (RetrofitClient.class) {
                if (retrofitInstance == null) {
                    // Log the base URL being used
                    Log.d(TAG, "Using BASE_URL: " + Constants.BASE_URL);

                    // Set up logging interceptor to log request/response body
                    HttpLoggingInterceptor loggingInterceptor = new HttpLoggingInterceptor();
                    loggingInterceptor.setLevel(HttpLoggingInterceptor.Level.BODY);

                    // Create OkHttpClient with logging and timeouts
                    OkHttpClient client = new OkHttpClient.Builder()
                            .addInterceptor(loggingInterceptor)
                            .connectTimeout(30, TimeUnit.SECONDS)  // Set connection timeout
                            .writeTimeout(30, TimeUnit.SECONDS)    // Set write timeout
                            .readTimeout(30, TimeUnit.SECONDS)     // Set read timeout
                            .build();

                    // Set up Gson with lenient parsing
                    Gson gson = new GsonBuilder()
                            .setLenient()
                            .create();

                    // Build Retrofit instance with our custom converter first
                    retrofitInstance = new Retrofit.Builder()
                            .baseUrl(Constants.BASE_URL)
                            .client(client)
                            .addConverterFactory(new StringConverterFactory(gson)) // Add our custom converter first
                            .addConverterFactory(GsonConverterFactory.create(gson)) // Then the default converter
                            .build();
                }
            }
        }
        return retrofitInstance;
    }

    // Method to get API service instance
    public static ApiService getApiService() {
        return getInstance().create(ApiService.class);
    }

    // Helper method to log the response body (for debugging)
    public static void logResponseBody(ResponseBody responseBody) {
        try {
            if (responseBody != null) {
                // Create a clone of the response body to avoid consuming it
                ResponseBody clonedBody = ResponseBody.create(
                        responseBody.contentType(),
                        responseBody.bytes()
                );

                // Log the response body as a string
                String responseString = clonedBody.string();
                Log.d(TAG, "Raw Response Body: " + responseString);
            }
        } catch (Exception e) {
            Log.e(TAG, "Error logging response body: ", e);
        }
    }

    // Method to handle a response from the server
    public static <T> void handleResponse(Call<T> call, final ApiCallback<T> callback) {
        call.enqueue(new Callback<T>() {
            @Override
            public void onResponse(Call<T> call, Response<T> response) {
                if (response.isSuccessful()) {
                    // Handle successful response
                    callback.onSuccess(response.body());
                } else {
                    // Handle failure response, such as a 404 or 500
                    try {
                        if (response.errorBody() != null) {
                            logResponseBody(response.errorBody());
                        }
                        callback.onFailure(new Throwable("Error code: " + response.code()));
                    } catch (Exception e) {
                        Log.e(TAG, "Error reading error body", e);
                        callback.onFailure(e);
                    }
                }
            }

            @Override
            public void onFailure(Call<T> call, Throwable t) {
                // Handle failure like network issues or parsing issues
                Log.e(TAG, "Network failure: ", t);
                callback.onFailure(t);
            }
        });
    }

    // Define a callback interface for handling success/failure
    public interface ApiCallback<T> {
        void onSuccess(T result);
        void onFailure(Throwable throwable);
    }
}