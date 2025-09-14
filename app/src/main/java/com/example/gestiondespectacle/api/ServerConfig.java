package com.example.gestiondespectacle.api;

import android.content.Context;
import android.content.SharedPreferences;

public class ServerConfig {
    private static final String PREFS_NAME = "ServerConfigPrefs";
    private static final String SERVER_URL_KEY = "server_url";
    private static String serverUrl = "http://172.18.0.227:8080/"; // Valeur par défaut

    public static void initialize(Context context, String url) {
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        serverUrl = prefs.getString(SERVER_URL_KEY, url);

        // Assure que l'URL se termine par un /
        if (!serverUrl.endsWith("/")) {
            serverUrl += "/";
        }
    }

    public static String getServerUrl() {
        return serverUrl;
    }

    public static void setServerUrl(Context context, String newUrl) {
        // Normalise l'URL
        if (!newUrl.startsWith("http://") && !newUrl.startsWith("https://")) {
            newUrl = "http://" + newUrl;
        }
        if (!newUrl.endsWith("/")) {
            newUrl += "/";
        }

        serverUrl = newUrl;
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        prefs.edit().putString(SERVER_URL_KEY, newUrl).apply();
    }
}