package com.example.demo.controller.DAO;

import com.example.demo.model.Mesure;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;

public class mesureDAO {

    public ObservableList<Mesure> getMesuresByCapteur(Connection conn, String idCapteur) {
        ObservableList<Mesure> mesures = FXCollections.observableArrayList();

        // Requête SQL correcte pour filtrer les mesures d'un capteur
        String query = "SELECT m.id_mesure_, m.horodatage, m.valeur, m.unite " +
                "FROM Mesure_ m " +
                "INNER JOIN Collecte_ c ON m.id_mesure_ = c.id_mesure_ " +
                "WHERE c.id_capt = ? " +
                "ORDER BY m.horodatage";

        try (PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, idCapteur);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                String idMesure = rs.getString("id_mesure_");
                String horodatage = rs.getString("horodatage"); // si tu veux le format SQLite tel quel
                double valeur = rs.getDouble("valeur");
                String unite = rs.getString("unite");

                Mesure mes = new Mesure(idMesure, horodatage, valeur, unite);
                mesures.add(mes);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return mesures;
    }

}
