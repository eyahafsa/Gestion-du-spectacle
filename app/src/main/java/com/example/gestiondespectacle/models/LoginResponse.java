package com.example.gestiondespectacle.models;

import com.google.gson.annotations.SerializedName;

public class LoginResponse {
    @SerializedName("access_token")
    private String accessToken;

    @SerializedName("refresh_token")
    private String refreshToken;

    @SerializedName("token_type")
    private String tokenType;

    @SerializedName("expires_in")
    private int expiresIn;

    @SerializedName("user")
    private Client user;

    // Constructeur
    public LoginResponse() {}

    // Getters
    public String getAccessToken() {
        return accessToken;
    }

    public String getRefreshToken() {
        return refreshToken;
    }

    public String getTokenType() {
        return tokenType;
    }

    public int getExpiresIn() {
        return expiresIn;
    }

    public Client getUser() {
        return user;
    }

    // Setters
    public void setAccessToken(String accessToken) {
        this.accessToken = accessToken;
    }

    public void setRefreshToken(String refreshToken) {
        this.refreshToken = refreshToken;
    }

    public void setTokenType(String tokenType) {
        this.tokenType = tokenType;
    }

    public void setExpiresIn(int expiresIn) {
        this.expiresIn = expiresIn;
    }



    // Méthode utilitaire pour obtenir le header d'authentification
    public String getAuthorizationHeader() {
        return tokenType + " " + accessToken;
    }

    // Vérifie si le token est toujours valide (simplifié)
    public boolean isTokenValid() {
        return accessToken != null && !accessToken.isEmpty();
    }

    public String getToken() {
        return accessToken;    }
}