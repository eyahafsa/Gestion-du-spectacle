package com.example.gestiondespectacle.models;



import static java.lang.reflect.Modifier.PROTECTED;

import com.google.gson.annotations.SerializedName;

public class LoginRequest {
    @SerializedName("email")
    private String email;

    @SerializedName("password")
    private String password;

    // Constructeur par défaut nécessaire pour la désérialisation
    public LoginRequest() {}

    // Constructeur avec paramètres
    public LoginRequest(String email, String password) {
        this.email = email;
        this.password = password;
    }

    // Getters et Setters
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    // Validation des champs
    public boolean isValid() {
        return email != null && !email.isEmpty() &&
                password != null && !password.isEmpty();
    }

    // Méthode pour afficher (sans le mot de passe pour des raisons de sécurité)
    @Override
    public String toString() {
        return "LoginRequest{" +
                "email=' + email + ''' + password='[PROTECTED]'" +
                '}';
    }
}