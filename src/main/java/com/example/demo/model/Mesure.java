package com.example.demo.model;

import javafx.beans.property.*;
import javafx.beans.value.ObservableValue;

public class Mesure {

    // === Propriétés JavaFX ===
    private final StringProperty idMesure;
    private final StringProperty horodatage;
    private final DoubleProperty valeur;
    private final StringProperty unite;

    // === Constructeurs ===
    public Mesure(String idMesure, String horodatage, double valeur, String unite) {
        this.idMesure = new SimpleStringProperty(idMesure);
        this.horodatage = new SimpleStringProperty(horodatage);
        this.valeur = new SimpleDoubleProperty(valeur);
        this.unite = new SimpleStringProperty(unite);
    }

    public Mesure() {
        this("", "", 0.0, "");
    }

    public static void add(Mesure mes) {
    }

    // === Getters classiques (pour usage normal) ===
    public String getIdMesure() {return idMesure.get();}

    public String getHorodatage() {return horodatage.get();}

    public double getValeur() {return valeur.get();}

    public String getUnite() {return unite.get();}

    // === Setters ===
    public void setIdMesure(String id) {this.idMesure.set(id);}

    public void setHorodatage(String horodatage) {this.horodatage.set(horodatage);}

    public void setValeur(double valeur) {this.valeur.set(valeur);}

    public void setUnite(String unite) {this.unite.set(unite);}

    public StringProperty idMesureProperty() {return idMesure;}

    public StringProperty horodatageProperty() {return horodatage;}

    public DoubleProperty valeurProperty() {return valeur;}

    public StringProperty uniteProperty() {return unite;}

    // === toString (pour debug) ===
    @Override
    public String toString() {
        return "Mesure{" +
                "id='" + getIdMesure() + '\'' +
                ", horodatage='" + getHorodatage() + '\'' +
                ", valeur=" + getValeur() +
                ", unite='" + getUnite() + '\'' +
                '}';
    }



}
