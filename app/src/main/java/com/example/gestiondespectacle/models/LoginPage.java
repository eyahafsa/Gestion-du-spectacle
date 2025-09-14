package com.example.gestiondespectacle.models;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.gestiondespectacle.R;
import com.example.gestiondespectacle.Services.AuthCallBack;
import com.example.gestiondespectacle.Services.AuthService;
import com.example.gestiondespectacle.api.ApiClient;

public class LoginPage extends AppCompatActivity {
    private EditText emailInput, passwordInput;
    private AuthService authService;
    private TextView createAccountLink; // Variable renommée pour cohérence

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login_page);

        // Initialisation des vues
        emailInput = findViewById(R.id.emailInput);
        passwordInput = findViewById(R.id.passwordInput);
        createAccountLink = findViewById(R.id.tvCreateAccount); // Correspond à l'ID dans votre XML

        // Configuration du clic pour le lien "Créer un compte"
        createAccountLink.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent signUpIntent = new Intent(LoginPage.this, SignUp.class);
                startActivity(signUpIntent);
            }
        });

        // Initialisation du service d'authentification
        String dynamicUrl = "http://172.18.0.227:8080/";
        authService = new AuthService(this, dynamicUrl);
        ApiClient.initialize(this, dynamicUrl);

        // Configuration du clic pour le bouton de connexion
        findViewById(R.id.btnLogin).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String email = emailInput.getText().toString().trim();
                String password = passwordInput.getText().toString().trim();

                if (email.isEmpty() || password.isEmpty()) {
                    Toast.makeText(LoginPage.this, "Veuillez remplir tous les champs", Toast.LENGTH_SHORT).show();
                    return;
                }

                authService.login(email, password, new AuthCallBack() {
                    @Override
                    public void onSuccess(Client user) {
                        Intent intent = new Intent(LoginPage.this, Reservation.class);
                        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                        startActivity(intent);
                        finish();
                    }

                    @Override
                    public void onError(String message) {
                        Toast.makeText(LoginPage.this, message, Toast.LENGTH_SHORT).show();
                    }
                });
            }
        });
    }
}