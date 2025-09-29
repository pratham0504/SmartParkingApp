package com.example.smartparkingapp.api;

import com.example.smartparkingapp.models.AvailabilityResponse;
import com.example.smartparkingapp.models.LoginResponse;
import com.example.smartparkingapp.models.RegistrationResponse;
import com.example.smartparkingapp.models.ParkingSpot;
import com.example.smartparkingapp.models.ParkingHistory;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Query;
import retrofit2.http.Url;

import java.util.List;
import java.util.Map;

public interface ApiService {

    @FormUrlEncoded
    @POST
    Call<LoginResponse> login(
            @Url String url,
            @Field("email") String email,
            @Field("password") String password
    );

    @FormUrlEncoded
    @POST
    Call<RegistrationResponse> register(
            @Url String url,
            @Field("name") String name,
            @Field("email") String email,
            @Field("password") String password
    );

    @POST
    @Headers("Content-Type: application/json")
    Call<ResponseBody> addParkingSpot(
            @Url String url,
            @Body Map<String, String> spotData
    );

    @FormUrlEncoded
    @POST
    Call<ResponseBody> addParkingHistory(
            @Url String url,
            @Field("spot_id") int spotId,
            @Field("user_id") int userId,
            @Field("timestamp") String timestamp
    );

    @GET
    Call<List<ParkingHistory>> getHistory(@Url String url);

    @GET
    Call<List<ParkingSpot>> getParkingSpots(@Url String url);

    @GET
    Call<ResponseBody> getSpotDetails(
            @Url String url,
            @Query("X") double X,
            @Query("Y") double Y,
            @Query("Name") String name,
            @Query("OBJECTID") int objectId,
            @Query("CODE") String code,
            @Query("TOTAL") String total,
            @Query("AREA_LOT") String areaLot
    );

    @GET("getAvailability")
    Call<AvailabilityResponse> getAvailability(@Query("spot_name") String spotName);

    // ✅ NEW: Reserve a spot and update CSV
    @FormUrlEncoded
    @POST
    Call<ResponseBody> reserveSlot(
            @Url String url,
            @Field("objectId") String objectId  // Updated field to use object_id instead of spot_name
    );
}