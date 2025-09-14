package com.example.gestiondespectacle.api;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;

import okhttp3.ConnectionSpec;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

import java.util.Arrays;
import java.util.concurrent.TimeUnit;

public class ApiClient {
    private static final String PREFS_NAME = "ApiConfig";
    private static final String KEY_BASE_URL = "base_url";


    private static volatile Retrofit retrofitInstance;
    private static String currentBaseUrl;

    public static synchronized void initialize(Context context, String baseUrl) {
        // Normalisation de l'URL
        if (!baseUrl.startsWith("http://") && !baseUrl.startsWith("https://")) {
            baseUrl = "http://" + baseUrl;
        }
        if (!baseUrl.endsWith("/")) {
            baseUrl += "/";
        }


        if (retrofitInstance == null || !baseUrl.equals(currentBaseUrl)) {
            HttpLoggingInterceptor loggingInterceptor = new HttpLoggingInterceptor();
            loggingInterceptor.setLevel(HttpLoggingInterceptor.Level.BODY);

            OkHttpClient okHttpClient = new OkHttpClient.Builder()
                    .connectTimeout(30, TimeUnit.SECONDS)
                    .readTimeout(30, TimeUnit.SECONDS)
                    .writeTimeout(30, TimeUnit.SECONDS)
                    .addInterceptor(chain -> {
                        Request request = chain.request();
                        Log.d("API_REQUEST", "Calling: " + request.url());
                        return chain.proceed(request);
                    })
                    .addInterceptor(loggingInterceptor)
                    .build();

            retrofitInstance = new Retrofit.Builder()
                    .baseUrl(baseUrl)
                    .client(okHttpClient)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();

            currentBaseUrl = baseUrl;
            Log.d("ApiClient", "New Retrofit instance created for: " + baseUrl);
        }
    }

    public static synchronized ApiInterface getApiService(Context context) {
        if (retrofitInstance == null) {
            SharedPreferences prefs = context.getApplicationContext().getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
            String baseUrl = prefs.getString(KEY_BASE_URL, null);
            if (baseUrl == null) {
                throw new IllegalStateException("ApiClient not initialized. Call initialize() first.");
            }
            initialize(context.getApplicationContext(), baseUrl);
        }
        return retrofitInstance.create(ApiInterface.class);
    }
    OkHttpClient client = new OkHttpClient.Builder()
            .addInterceptor(chain -> {
                Request request = chain.request();
                Log.d("API_REQUEST", "URL: " + request.url());
                Log.d("API_REQUEST", "Headers: " + request.headers());
                return chain.proceed(request);
            })
            .addNetworkInterceptor(new HttpLoggingInterceptor().setLevel(HttpLoggingInterceptor.Level.BODY))
            .build();
    public static synchronized void reset() {
        retrofitInstance = null;
        currentBaseUrl = null;
    }
}