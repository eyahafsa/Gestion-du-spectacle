package com.example.gestiondespectacle.Services;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;

import com.example.gestiondespectacle.Services.AuthCallBack;
import com.example.gestiondespectacle.models.Client;
import com.example.gestiondespectacle.models.LoginPage;
import com.example.gestiondespectacle.models.LoginRequest;


import com.example.gestiondespectacle.models.Client;

import com.example.gestiondespectacle.api.ApiInterface;

import java.util.Map;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class AuthService {

    private Context context;
    private final ApiInterface apiInterface;
    private SharedPreferences sharedPreferences;

    public AuthService(Context context, String baseUrl) {
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(baseUrl)
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        apiInterface = retrofit.create(ApiInterface.class);
        sharedPreferences = context.getSharedPreferences("auth_prefs", Context.MODE_PRIVATE);
    }





    private void saveAuthToken(String token) {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString("auth_token", token);
        editor.apply();
    }

    public String getAuthToken() {
        return sharedPreferences.getString("auth_token", null);
    }

    public boolean isLoggedIn() {
        return getAuthToken() != null;
    }

    public void login(String email, String password, AuthCallBack callback) {
        LoginRequest request = new LoginRequest(email, password);

        apiInterface.loginUser(request).enqueue(new Callback<Map<String, String>>() {
            @Override
            public void onResponse(Call<Map<String, String>> call, Response<Map<String, String>> response) {
                System.out.println(response.isSuccessful());
                System.out.println(response.body());

                if (response.isSuccessful() && response.body() != null) {
                    Map<String, String> map = response.body();

                    if (map.containsKey("message")) {
                        // simulate User creation or login
                        Client user = new Client(); // tu peux ajouter des champs si tu veux plus tard
                        saveAuthToken("dummy_token");
                        callback.onSuccess(user);
                    } else {
                        callback.onError("Erreur: " + map.getOrDefault("error", "Erreur inconnue"));
                    }
                } else {
                    callback.onError("Email ou mot de passe incorrect");
                }
            }

            @Override
            public void onFailure(Call<Map<String, String>> call, Throwable t) {
                callback.onError("Erreur de connexion: " + t.getMessage());
            }
        });

    }



    public void logout() {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.remove("auth_token");
        editor.apply();

        // Rediriger vers la page de login
        Intent intent = new Intent(context, LoginPage.class);
        context.startActivity(intent);
    }
}