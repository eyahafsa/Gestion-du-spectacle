package com.example.gestiondespectacle.models;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import android.content.Intent;

import com.example.gestiondespectacle.R;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnSignIn = findViewById(R.id.btnSignIn);
        LinearLayout cardContainer = findViewById(R.id.cardContainer);

        // Animation des cartes (votre code existant)
        if (cardContainer != null && cardContainer.getChildCount() > 0) {
            View firstChild = cardContainer.getChildAt(0);
            if (firstChild instanceof CardView) {
                CardView firstCard = (CardView) firstChild;
                firstCard.setAlpha(0f);
                firstCard.setTranslationY(50f);
                firstCard.animate()
                        .alpha(1f)
                        .translationY(0f)
                        .setStartDelay(300)
                        .setDuration(600)
                        .start();
            }
        }

        // Un seul listener pour le bouton
        btnSignIn.setOnClickListener(v -> {
            // Animation du bouton
            v.animate()
                    .alpha(0.7f)
                    .setDuration(150)
                    .withEndAction(() -> v.animate()
                            .alpha(1f)
                            .setDuration(150)
                            .start())
                    .start();

            // Navigation vers LoginPage
            Intent i = new Intent(MainActivity.this, SpectacleList.class);
            startActivity(i);
            Toast.makeText(MainActivity.this, "Redirection vers la page de spectacle", Toast.LENGTH_SHORT).show();
        });
    }}