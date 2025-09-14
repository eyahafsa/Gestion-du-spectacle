package com.example.gestiondespectacle.Services;


import com.example.gestiondespectacle.models.Client;

public interface AuthCallBack {
    void onSuccess(Client client);
    void onError(String message);
}