package com.example.smartparkingapp.api;

import com.example.smartparkingapp.models.RegistrationResponse;
import com.google.gson.Gson;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;

import okhttp3.ResponseBody;
import retrofit2.Converter;
import retrofit2.Retrofit;

/**
 * A custom converter factory that handles cases where the server returns a string
 * instead of a JSON object for certain endpoints
 */
public class StringConverterFactory extends Converter.Factory {

    private final Gson gson;

    public StringConverterFactory(Gson gson) {
        this.gson = gson;
    }

    @Override
    public Converter<ResponseBody, ?> responseBodyConverter(
            Type type, Annotation[] annotations, Retrofit retrofit) {

        // Handle registration response specifically
        if (type == RegistrationResponse.class) {
            return new Converter<ResponseBody, RegistrationResponse>() {
                @Override
                public RegistrationResponse convert(ResponseBody value) throws IOException {
                    String responseString = value.string();

                    try {
                        // First try normal JSON parsing
                        return gson.fromJson(responseString, RegistrationResponse.class);
                    } catch (Exception e) {
                        // If that fails, create a RegistrationResponse object manually
                        // Assuming server returns success message when registration succeeds
                        if (responseString.toLowerCase().contains("success")) {
                            return new RegistrationResponse(true, responseString);
                        } else {
                            return new RegistrationResponse(false, responseString);
                        }
                    }
                }
            };
        }

        // For other types, return null to let the next converter handle it
        return null;
    }
}