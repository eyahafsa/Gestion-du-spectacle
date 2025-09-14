package com.example.gestiondespectacle.models;

import android.os.Bundle;
import android.view.View;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.example.gestiondespectacle.R;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class Reservation extends AppCompatActivity {

    private MaterialToolbar toolbar;
    private TextView spectacleTitle, spectacleDate, spectacleLocation;
    private TextView ticketPrice, totalPrice, seatsSelected, categoryDescription;
    private SeekBar seatsSeekBar;
    private ChipGroup categoryGroup;
    private View payButton;

    private double basePrice = 79.90; // Prix par défaut (Premium)
    private int selectedSeats = 1;

    // Définition des catégories
    private final String[] categories = {"Premium", "Standard", "Économique"};
    private final double[] prices = {79.90, 49.90, 29.90};
    private final String[] descriptions = {
            "Placement avant, accès VIP, cocktail inclus",
            "Placement central, bon rapport qualité-prix",
            "Placement arrière, accès standard"
    };
    private final int[] colors = {R.color.premium_color, R.color.standard_color, R.color.economy_color};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reservation);

        initViews();
        setupToolbar();
        displaySpectacleInfo();
        setupCategories();
        setupSeekBar();
        setupPaymentButton();
        updatePrices();
    }

    private void initViews() {
        toolbar = findViewById(R.id.toolbar);
        spectacleTitle = findViewById(R.id.spectacle_title);
        spectacleDate = findViewById(R.id.spectacle_date);
        spectacleLocation = findViewById(R.id.spectacle_location);
        ticketPrice = findViewById(R.id.ticket_price);
        totalPrice = findViewById(R.id.total_price);
        seatsSelected = findViewById(R.id.seats_selected);
        seatsSeekBar = findViewById(R.id.seats_seekbar);
        categoryGroup = findViewById(R.id.category_group);
        categoryDescription = findViewById(R.id.category_description);
        payButton = findViewById(R.id.pay_button);
    }

    private void setupToolbar() {
        toolbar.setNavigationOnClickListener(v -> finish());
    }

    private void displaySpectacleInfo() {
        Spectacle spectacle = getIntent().getParcelableExtra("spectacle");
        if (spectacle != null) {
            spectacleTitle.setText(spectacle.getTitre());

            // Formater la date correctement
            try {
                SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.getDefault());
                SimpleDateFormat outputFormat = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
                Date date = inputFormat.parse(spectacle.getDateS());
                spectacleDate.setText(outputFormat.format(date));
            } catch (Exception e) {
                spectacleDate.setText(spectacle.getDateS()); // Fallback
            }

            // Afficher le lieu et la ville
            String locationText = spectacle.getLieu().getNomLieu() + ", "
                    + extractCityFromAddress(spectacle.getLieu().getAdresse());
            spectacleLocation.setText(locationText);
        }
    }

    // Méthode pour extraire la ville de l'adresse
    private String extractCityFromAddress(String address) {
        if (address == null || address.isEmpty()) {
            return "";
        }
        String[] parts = address.split(",");
        if (parts.length > 1) {
            // Prendre le dernier élément après la virgule et supprimer le code postal
            return parts[parts.length - 1].trim().replaceAll("\\d+", "").trim();
        }
        return address;
    }

    private void setupCategories() {
        for (int i = 0; i < categories.length; i++) {
            Chip chip = new Chip(this);
            chip.setText(categories[i]);
            chip.setTag(i); // Stocker l'index pour référence
            chip.setCheckable(true);
            chip.setChipBackgroundColorResource(R.color.chip_state_color);
            chip.setChipStrokeColorResource(colors[i]);
            chip.setChipStrokeWidth(2f);
            chip.setTextAppearanceResource(R.style.ChipTextAppearance);

            chip.setOnClickListener(v -> {
                int position = (int) v.getTag();
                basePrice = prices[position];
                categoryDescription.setText(descriptions[position]);
                updatePrices();
            });

            categoryGroup.addView(chip);
        }
        // Sélectionner Premium par défaut
        ((Chip)categoryGroup.getChildAt(0)).setChecked(true);
        categoryDescription.setText(descriptions[0]);
    }

    private void setupSeekBar() {
        seatsSeekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                selectedSeats = progress + 1;
                updatePrices();
            }
            @Override public void onStartTrackingTouch(SeekBar seekBar) {}
            @Override public void onStopTrackingTouch(SeekBar seekBar) {}
        });
    }

    private void setupPaymentButton() {
        payButton.setOnClickListener(v -> {
            int selectedChipId = categoryGroup.getCheckedChipId();
            Chip selectedChip = findViewById(selectedChipId);
            String category = selectedChip != null ? selectedChip.getText().toString() : "Inconnue";

            String confirmation = String.format(Locale.FRANCE,
                    "Réservation confirmée!\n\n" +
                            "Spectacle: %s\n" +
                            "Catégorie: %s\n" +
                            "Places: %d\n" +
                            "Total: %.2f€",
                    spectacleTitle.getText(),
                    category,
                    selectedSeats,
                    basePrice * selectedSeats);

            Toast.makeText(this, confirmation, Toast.LENGTH_LONG).show();
            finish();
        });
    }

    private void updatePrices() {
        NumberFormat format = NumberFormat.getCurrencyInstance(Locale.FRANCE);
        ticketPrice.setText(format.format(basePrice));
        totalPrice.setText(format.format(basePrice * selectedSeats));
        seatsSelected.setText(String.format(Locale.FRANCE, "%d place%s",
                selectedSeats, selectedSeats > 1 ? "s" : ""));
    }
}