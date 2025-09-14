package com.example.gestiondespectacle.models;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.example.gestiondespectacle.R;
import com.google.android.material.button.MaterialButton;

public class SpectacleDetail extends AppCompatActivity {
    private static final String TAG = "SpectacleDetail";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_spectacle_detail);

        // Initialisation des vues
        TextView titleView = findViewById(R.id.spectacle_title);
        TextView dateView = findViewById(R.id.spectacle_date);
        TextView locationView = findViewById(R.id.spectacle_location);
        TextView descriptionView = findViewById(R.id.spectacle_description);
        MaterialButton bookButton = findViewById(R.id.book_button);

        // Debug: Afficher toutes les clés de l'Intent
        logIntentExtras();

        // Récupérer les données du spectacle
        Intent intent = getIntent();
        String title = getStringExtraSafe(intent, "title", "Titre non disponible");
        String date = getStringExtraSafe(intent, "date", "Date non disponible");
        String location = getStringExtraSafe(intent, "location", "Lieu non disponible");
        String city = getStringExtraSafe(intent, "city", "Ville non disponible");

        // Essayer plusieurs clés possibles pour la description
        String description = getStringExtraSafe(intent, "description",
                getStringExtraSafe(intent, "desc",
                        getStringExtraSafe(intent, "descriptionText",
                                "Description non disponible")));

        // Configuration des données
        titleView.setText(title);
        dateView.setText(date);
        locationView.setText(String.format("%s, %s", location, city));
        descriptionView.setText(description);

        // Gestion des clics
        bookButton.setOnClickListener(v -> {
            Intent reservationIntent = new Intent(SpectacleDetail.this, LoginPage.class);
            reservationIntent.putExtra("title", title);
            reservationIntent.putExtra("date", date);
            reservationIntent.putExtra("location", String.format("%s, %s", location, city));
            startActivity(reservationIntent);
        });
    }

    private String getStringExtraSafe(Intent intent, String key, String defaultValue) {
        try {
            return intent.getStringExtra(key) != null ? intent.getStringExtra(key) : defaultValue;
        } catch (Exception e) {
            Log.e(TAG, "Error getting extra: " + key, e);
            return defaultValue;
        }
    }

    private void logIntentExtras() {
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            for (String key : extras.keySet()) {
                Log.d(TAG, "Intent Extra - Key: " + key + " - Value: " + extras.get(key));
            }
        } else {
            Log.d(TAG, "No extras found in Intent");
        }
    }
}