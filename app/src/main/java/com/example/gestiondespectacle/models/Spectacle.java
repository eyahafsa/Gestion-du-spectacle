package com.example.gestiondespectacle.models;

import com.google.gson.annotations.SerializedName;

public class Spectacle {
    private int idSpec;
    private String titre;
    private String dateS;
    private double dureeS;
    private Lieu lieu;
    private double hdebut;
     @SerializedName("description") // Annotation GSON
    private String description;
    // Getters et Setters
    public int getIdSpec() { return idSpec; }
    public String getTitre() { return titre; }
    public String getDateS() { return dateS; }
    public double getDureeS() { return dureeS; }
    public Lieu getLieu() { return lieu; }
    public double getHdebut() { return hdebut; }
    public String getDescription() {
        return description;
    }
    public String getDate() {
        return dateS;
    }
    // Classe interne pour Lieu
    public static class Lieu {
        private int idLieu;
        private String nomLieu;
        private String adresse;
        private int capacite;

        // Getters et Setters
        public int getIdLieu() { return idLieu; }
        public String getNomLieu() { return nomLieu; }
        public String getAdresse() { return adresse; }

        public int getCapacite() { return capacite; }
    }
}