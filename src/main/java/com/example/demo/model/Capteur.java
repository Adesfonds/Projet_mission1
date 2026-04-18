package com.example.demo.model;

import java.util.List;

public class Capteur {

    private String id_capteur;
    private String type_capteur;
    private String modele_capteur;
    private String fabricant;
    private String localisation_capteur;
    private String unite_mesure;
    private String date_capteur;
    private double seul_min;
    private double seul_max;

    private List<Mesure> mesures;

    public Capteur(String id_capteur, String type_capteur, String modele_capteur,
                   String fabricant, String localisation_capteur,
                   String unite_mesure, String date_capteur,
                   double seul_min, double seul_max) {
        this.id_capteur = id_capteur;
        this.type_capteur = type_capteur;
        this.modele_capteur = modele_capteur;
        this.fabricant = fabricant;
        this.localisation_capteur = localisation_capteur;
        this.unite_mesure = unite_mesure;
        this.date_capteur = date_capteur;
        this.seul_min = seul_min;
        this.seul_max = seul_max;
    }

    public String getId_capteur() {return id_capteur;}

    public void setId_capteur(String id_capteur) {this.id_capteur = id_capteur;}

    public String getType_capteur() {return type_capteur;}

    public void setType_capteur(String type_capteur) {this.type_capteur = type_capteur;}

    public String getModele_capteur() {return modele_capteur;}

    public void setModele_capteur(String modele_capteur) {this.modele_capteur = modele_capteur;}

    public String getFabricant() {return fabricant;}

    public void setFabricant(String fabricant) {this.fabricant = fabricant;}

    public String getLocalisation_capteur() {return localisation_capteur;}

    public void setLocalisation_capteur(String localisation_capteur) {this.localisation_capteur = localisation_capteur;}

    public String getUnite_mesure() {return unite_mesure;}

    public void setUnite_mesure(String unite_mesure) {this.unite_mesure = unite_mesure;}

    public String getDate_capteur() {return date_capteur;}

    public void setDate_capteur(String date_capteur) {this.date_capteur = date_capteur;}

    public double getSeul_min() {return seul_min;}

    public void setSeul_min(double seul_min) {this.seul_min = seul_min;}

    public double getSeul_max() {return seul_max;}

    public void setSeul_max(double seul_max) {this.seul_max = seul_max;}

    public List<Mesure> getMesures() {return mesures;}

    public void setMesures(List<Mesure> mesures) {this.mesures = mesures;}

    @Override
    public String toString() {
        return "Capteur{" +
                "id='" + id_capteur + '\'' +
                ", type='" + type_capteur + '\'' +
                ", modele='" + modele_capteur + '\'' +
                ", localisation='" + localisation_capteur + '\'' +
                ", unite='" + unite_mesure + '\'' +
                '}';
    }
}
