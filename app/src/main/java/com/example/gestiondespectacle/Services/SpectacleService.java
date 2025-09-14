package com.example.gestiondespectacle.Services;

import android.util.Log;
import com.example.gestiondespectacle.api.ApiInterface;
import com.example.gestiondespectacle.models.Spectacle;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class SpectacleService {
    private static final String TAG = "SpectacleService";
    private final ApiInterface apiInterface;

    public SpectacleService(ApiInterface apiInterface) {
        this.apiInterface = apiInterface;
    }

    public void fetchSpectacles(SpectacleCallback callback) {
        Log.d(TAG, "Début de la récupération des spectacles");

        apiInterface.getSpectacles().enqueue(new Callback<List<Spectacle>>() {
            @Override
            public void onResponse(Call<List<Spectacle>> call, Response<List<Spectacle>> response) {
                if (response.isSuccessful()) {
                    List<Spectacle> spectacles = response.body() != null ?
                            response.body() : Collections.emptyList();

                    Log.d(TAG, "Récupération réussie. Nombre de spectacles: " + spectacles.size());
                    callback.onSuccess(spectacles);
                } else {
                    String errorMsg = "Erreur serveur: " + response.code();
                    try {
                        if (response.errorBody() != null) {
                            errorMsg += " - " + response.errorBody().string();
                        }
                    } catch (IOException e) {
                        errorMsg += " (Erreur de lecture du corps de réponse)";
                    }
                    Log.e(TAG, errorMsg);
                    callback.onError(errorMsg);
                }
            }

            @Override
            public void onFailure(Call<List<Spectacle>> call, Throwable t) {
                String errorMsg = "Erreur réseau: " + t.getMessage();
                Log.e(TAG, errorMsg, t);
                callback.onError(errorMsg);
            }
        });
    }

    public interface SpectacleCallback {
        void onSuccess(List<Spectacle> spectacles);
        void onError(String message);
    }
}