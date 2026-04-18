package com.example.demo.controller.DAO;

import com.example.demo.model.Capteur;
import com.example.demo.model.Mesure;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class capteurDAO {

    /**
     * Récupère tous les capteurs depuis la base SQLite
     * @param conn connexion active à la base
     * @return liste de Capteur
     */
    public static List<Capteur> getAllCapteurs(Connection conn) {
        List<Capteur> capteurs = new ArrayList<>();
        String sql = "SELECT * FROM Capteur_";

        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Capteur cap = new Capteur(
                        rs.getString("id_capt"),
                        rs.getString("type_capteur"),
                        rs.getString("modele_"),
                        rs.getString("fabricant"),
                        rs.getString("localisation"),
                        rs.getString("unite_mesure"),
                        rs.getString("date_mise_service_"),
                        rs.getDouble("seuil_min"),
                        rs.getDouble("seuil_max")
                );
                capteurs.add(cap);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return capteurs;
    }

}
