package com.example.smartparkingapp.utils;

import android.content.Context;
import android.util.Log;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import java.util.Map;

public class RequestHandler {

    private static RequestQueue requestQueue;

    // Initialize the RequestQueue
    public static void init(Context context) {
        if (requestQueue == null) {
            requestQueue = Volley.newRequestQueue(context.getApplicationContext());
        }
    }

    // Post request method with custom ResponseListener and ErrorListener
    public static void postRequest(String url, Map<String, String> params,
                                   final ResponseListener responseListener,
                                   final ErrorListener errorListener) {

        StringRequest stringRequest = new StringRequest(Request.Method.POST, url,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        // Call the custom response listener when response is received
                        responseListener.onResponse(response);
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(com.android.volley.VolleyError error) {
                        // Call the custom error listener when error occurs
                        errorListener.onErrorResponse(error);
                    }
                }) {
            @Override
            protected Map<String, String> getParams() {
                return params;  // Return the parameters to be sent in the POST request
            }
        };

        // Add the request to the RequestQueue
        if (requestQueue != null) {
            requestQueue.add(stringRequest);
        } else {
            Log.e("RequestHandler", "RequestQueue not initialized. Call init(context) first.");
        }
    }

    // Custom interface for successful responses
    public interface ResponseListener {
        void onResponse(String response);
    }

    // Custom interface for error handling
    public interface ErrorListener {
        void onErrorResponse(com.android.volley.VolleyError error);
    }
}