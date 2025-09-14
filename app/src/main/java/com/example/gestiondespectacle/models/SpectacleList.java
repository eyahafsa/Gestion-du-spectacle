package com.example.gestiondespectacle.models;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.gestiondespectacle.R;
import com.example.gestiondespectacle.adapters.SpectacleAdapter;
import com.example.gestiondespectacle.api.ApiClient;
import com.example.gestiondespectacle.api.ApiInterface;
import com.example.gestiondespectacle.Services.SpectacleService;
import com.google.android.material.chip.Chip;

import java.util.ArrayList;
import java.util.List;

public class SpectacleList extends AppCompatActivity implements SpectacleAdapter.OnItemClickListener {
    private static final String TAG = "SpectacleList";
    private RecyclerView spectaclesGrid;
    private TextView emptyView;
    private EditText searchInput;
    private Chip filterTitle, filterDate, filterLocation, filterCity;
    private String currentFilter = "title";
    private List<Spectacle> allSpectacles = new ArrayList<>();
    private SpectacleAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_spectacle_list);

        initializeViews();
        setupRecyclerView();
        setupSearch();
        setupFilters();
        loadSpectaclesFromApi();
    }

    private void initializeViews() {
        spectaclesGrid = findViewById(R.id.spectacles_grid);
        emptyView = findViewById(R.id.empty_view);
        searchInput = findViewById(R.id.search_input);
        filterTitle = findViewById(R.id.filter_title);
        filterDate = findViewById(R.id.filter_date);
        filterLocation = findViewById(R.id.filter_location);
        filterCity = findViewById(R.id.filter_city);
    }

    private void setupRecyclerView() {
        spectaclesGrid.setLayoutManager(new GridLayoutManager(this, 2));
        adapter = new SpectacleAdapter(new ArrayList<>(), this);
        spectaclesGrid.setAdapter(adapter);
    }

    private void loadSpectaclesFromApi() {
        Log.d(TAG, "Initialisation du chargement des spectacles");

        ApiInterface apiInterface = ApiClient.getApiService(this);
        SpectacleService service = new SpectacleService(apiInterface);

        service.fetchSpectacles(new SpectacleService.SpectacleCallback() {
            @Override
            public void onSuccess(List<Spectacle> spectacles) {
                Log.d(TAG, "Données reçues avec succès. Nombre: " + spectacles.size());
                runOnUiThread(() -> {
                    allSpectacles = spectacles;
                    adapter.updateData(spectacles);
                    updateEmptyView();
                });
            }

            @Override
            public void onError(String message) {
                Log.e(TAG, "Erreur: " + message);
                runOnUiThread(() -> {
                    Toast.makeText(SpectacleList.this,
                            "Erreur de chargement: " + message, Toast.LENGTH_LONG).show();
                    updateEmptyView();
                });
            }
        });
    }

    private void updateEmptyView() {
        emptyView.setVisibility(adapter.getItemCount() == 0 ? View.VISIBLE : View.GONE);
    }

    private void setupSearch() {
        searchInput.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterData(s.toString());
            }
            @Override public void afterTextChanged(Editable s) {}
        });
    }

    private void setupFilters() {
        filterTitle.setOnClickListener(v -> updateFilter("title"));
        filterDate.setOnClickListener(v -> updateFilter("date"));
        filterLocation.setOnClickListener(v -> updateFilter("location"));
        filterCity.setOnClickListener(v -> updateFilter("city"));
    }

    private void updateFilter(String filterType) {
        currentFilter = filterType;
        filterTitle.setChecked(filterType.equals("title"));
        filterDate.setChecked(filterType.equals("date"));
        filterLocation.setChecked(filterType.equals("location"));
        filterCity.setChecked(filterType.equals("city"));
        filterData(searchInput.getText().toString());
    }

    private void filterData(String query) {
        List<Spectacle> filtered = new ArrayList<>();
        for (Spectacle s : allSpectacles) {
            String field = "";
            switch (currentFilter) {
                case "title": field = s.getTitre(); break;
                case "date": field = s.getDateS(); break;
                case "location": field = s.getLieu().getNomLieu(); break;
                case "city": field = extractCityFromAddress(s.getLieu().getAdresse()); break;
            }
            if (field.toLowerCase().contains(query.toLowerCase())) {
                filtered.add(s);
            }
        }
        adapter.updateData(filtered);
        updateEmptyView();
    }

    @Override
    public void onItemClick(Spectacle spectacle) {
        Intent intent = new Intent(this, SpectacleDetail.class);

        // Formatage des données pour SpectacleDetail
        String heureDebut = String.format("%02.0f:%02.0f",
                Math.floor(spectacle.getHdebut()),
                (spectacle.getHdebut() % 1) * 60);

        intent.putExtra("title", spectacle.getTitre());
        intent.putExtra("date", spectacle.getDateS().substring(0, 10) + " • " + heureDebut);
        intent.putExtra("location", spectacle.getLieu().getNomLieu());
        intent.putExtra("city", extractCityFromAddress(spectacle.getLieu().getAdresse()));

        // Ajoutez cette ligne pour passer la description
        intent.putExtra("description", spectacle.getDescription()); // Assurez-vous que votre classe Spectacle a cette méthode

        startActivity(intent);
    }

    private String extractCityFromAddress(String adresse) {
        String[] parts = adresse.split(",");
        if (parts.length > 1) {
            return parts[parts.length - 1].trim().replaceAll("[0-9]", "").trim();
        }
        return adresse;
    }
}