package com.example.gestiondespectacle.models;

import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.example.gestiondespectacle.R;

public class SignUp extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_up);

        // Bouton retour
        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        // Bouton d'inscription
        findViewById(R.id.btnSignUp).setOnClickListener(v -> {
            // Ici vous ajouterez la logique d'inscription
            Toast.makeText(this, "Inscription en cours...", Toast.LENGTH_SHORT).show();
        });
    }
}