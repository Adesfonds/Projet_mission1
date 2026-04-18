package com.example.demo.controller;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import java.util.logging.Level;
import java.util.logging.Logger;

public class ConnectionDB {

    // Si ton fichier vercorium.sqlite est dans src/main/resources
    private static final String DB_URL = "jdbc:sqlite:src/main/resources/vercorium.sqlite";

    public static Connection dbConn() {
        Connection conn = null;
        try {
            // Charger le driver SQLite
            Class.forName("org.sqlite.JDBC");

            conn = DriverManager.getConnection(DB_URL);
            System.out.println("✅ Connexion SQLite OK");

        } catch (ClassNotFoundException e) {
            System.err.println("❌ Driver SQLite non trouvé !");
            e.printStackTrace();
        } catch (SQLException ex) {
            System.err.println("❌ Erreur de connexion DB");
            Logger.getLogger(ConnectionDB.class.getName()).log(Level.SEVERE, null, ex);
        }
        return conn;
    }
}
