package com.example.demo.controller;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.util.Duration;

import java.net.InetAddress;

public class Connexion {

    @FXML
    private Circle circle;

    @FXML
    private Label labelStatus;

    @FXML
    public void initialize() {
        // Vérification immédiate
        verifierConnexion();

        // Vérification toutes les 5 secondes
        Timeline timeline = new Timeline(
                new KeyFrame(Duration.seconds(5), event -> verifierConnexion())
        );
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();
    }

    private void verifierConnexion() {
        new Thread(() -> {
            boolean connecte = false;
            try {
                InetAddress adresse = InetAddress.getByName("8.8.8.8");
                connecte = adresse.isReachable(2000);
            } catch (Exception e) {
                connecte = false;
            }

            boolean finalConnecte = connecte;

            // Mise à jour UI
            Platform.runLater(() -> {
                if (finalConnecte) {
                    circle.setFill(Color.LIMEGREEN); // vert
                    labelStatus.setText("Internet connecté ✅");
                } else {
                    circle.setFill(Color.RED);       // rouge
                    labelStatus.setText("Pas de connexion ❌");
                }
            });
        }).start();
    }
}
