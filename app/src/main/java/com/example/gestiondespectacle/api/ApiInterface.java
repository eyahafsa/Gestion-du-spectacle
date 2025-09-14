package com.example.gestiondespectacle.api;
import android.content.Context;
import android.content.SharedPreferences;

import com.example.gestiondespectacle.models.Client;
import com.example.gestiondespectacle.models.LoginRequest;

import com.example.gestiondespectacle.models.Reservation;
import com.example.gestiondespectacle.models.Spectacle;
import com.example.gestiondespectacle.models.Client;
import com.example.gestiondespectacle.models.AuthResponse;

import java.util.List;
import java.util.Map;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Query;

public interface ApiInterface {

    // Authentication endpoints
    @POST("auth/")
    Call<Map<String, String>> loginUser(@Body LoginRequest loginRequest);


    @POST("auth/register")
    Call<AuthResponse> registerUser(@Body Client user);

    @GET("api/spectacles")  // Avec le préfixe /api
    Call<List<Spectacle>> getSpectacles();

    @GET("spectacles")
    Call<List<Spectacle>> getSpectacles(
            @Query("page") int page,
            @Query("limit") int limit,
            @Query("category") String category,
            @Query("sort") String sort
    );


    @POST("auth/refresh")
    Call<AuthResponse> refreshToken(@Header("Authorization") String refreshToken);

    // Spectacle endpoints
    @GET("spectacles")
    Call<List<Spectacle>> getAllSpectacles();

    @GET("spectacles")
    Call<List<Spectacle>> getSpectaclesByCategory(@Query("category") String category);

    @GET("spectacles/{id}")
    Call<Spectacle> getSpectacleDetails(@Path("id") int spectacleId);

    // Reservation endpoints
    @POST("reservations")
    Call<Reservation> createReservation(
            @Header("Authorization") String token,
            @Body Reservation reservation
    );

    @GET("reservations/user")
    Call<List<Reservation>> getUserReservations(
            @Header("Authorization") String token
    );

    @GET("reservations/{id}")
    Call<Reservation> getReservationDetails(
            @Header("Authorization") String token,
            @Path("id") int reservationId
    );
}
