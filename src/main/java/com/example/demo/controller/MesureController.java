package com.example.demo.controller;

import com.example.demo.controller.DAO.mesureDAO;
import com.example.demo.model.Capteur;
import com.example.demo.model.Mesure;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.paint.Stop;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.stage.Window;

import javax.sound.midi.Sequencer;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.FileSystem;
import java.sql.Connection;

public class MesureController {

    public Button buttonretour;
    public Button id_transfere;
    public Button buttonfraiche;
    public TextArea zoneAlerte;
    @FXML private TableView<Mesure> table;
    @FXML private TableColumn<Mesure, String> tabledate;
    @FXML private TableColumn<Mesure, Double> tableval;
    @FXML private TableColumn<Mesure, String> tableunite;

    private final mesureDAO dao = new mesureDAO();
    private Capteur capteurSelectionne; // Capteur reçu depuis CapteurController

    @FXML
    public void initialize() {
        // Définir les colonnes du tableau
        tabledate.setCellValueFactory(new PropertyValueFactory<>("horodatage"));
        tableval.setCellValueFactory(new PropertyValueFactory<>("valeur"));
        tableunite.setCellValueFactory(new PropertyValueFactory<>("unite"));
    }

    // Méthode appelée depuis CapteurController pour passer le capteur sélectionné
    public void setCapteur(Capteur capteur) {
        this.capteurSelectionne = capteur;
        if (capteur != null) {
            loadMesures();
        }
    }

    private void loadMesures() {
        new Thread(() -> {
            try (Connection conn = ConnectionDB.dbConn()) {
                if (conn != null) {

                    ObservableList<Mesure> mesures = FXCollections.observableArrayList(
                            dao.getMesuresByCapteur(conn, capteurSelectionne.getId_capteur())
                    );

                    Platform.runLater(() -> {
                        table.setItems(mesures);

                        // Vérifier chaque mesure et alerter si besoin
                        for (Mesure m : mesures) {
                            verifierEtAlerter(m.getValeur(), capteurSelectionne);
                        }
                    });

                } else {
                    System.err.println("❌ Erreur de connexion à la base de données");
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }).start();
    }


    private boolean seuilDepasse(double valeur, Capteur capteur) {
        return valeur < capteur.getSeul_min() || valeur > capteur.getSeul_max();
    }

    private void afficherAlerte() {

        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Alerte");
        alert.setHeaderText(null);
        alert.setContentText("Seuil critique dépassé !");

        alert.showAndWait();
    }

    private void verifierEtAlerter(double valeur, Capteur capteur) {


        if (capteur == null) {
            return;
        }

        if (seuilDepasse(valeur, capteur)) {
            jouerSonAlerte();
            afficherAlerte();

        }
        
    }

    // Bouton "Retour" → revenir à la fenêtre des capteurs
    @FXML
    public void button_retour(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/demo/uti_capteur.fxml"));
            Parent root = loader.load();

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Bouton "Rafraîchir" → recharge les mesures du capteur sélectionné
    @FXML
    public void button_fraiche(ActionEvent event) {
        if (capteurSelectionne != null) {
            loadMesures();
        }
    }


    public void transfere() {
        if (table.getItems().isEmpty()) {
            System.out.println("Aucune donnée à exporter.");
            return;
        }

        // Ouvrir FileChooser pour que l'utilisateur choisisse où sauvegarder
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Exporter les mesures en SQL");
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Fichier SQL", "*.sql"));

        Window stage = null;
        File file = fileChooser.showSaveDialog(stage);
        if (file == null) return; // L'utilisateur a annulé

        try (FileWriter fw = new FileWriter(file)) {
            // Création de la table si elle n'existe pas
            fw.write("CREATE TABLE IF NOT EXISTS mesures (\n" +
                    "id_mesure VARCHAR(100) primary key,\n" +
                    "horodatage VARCHAR(200),\n" +
                    "valeur DOUBLE,\n" +
                    "unite VARCHAR(20)\n" +
                    ");\n\n");

            // Boucle sur chaque mesure pour générer les INSERT

            for (Mesure mesure : table.getItems()) {
                String horodatage = mesure.getHorodatage() != null ? mesure.getHorodatage().replace("'", "''") : "";
                String unite = mesure.getUnite() != null ? mesure.getUnite().replace("'", "''") : "";
                Double valeur = mesure.getValeur();

                String valeurStr = (valeur != null) ? valeur.toString() : "NULL";
                String sql = String.format(
                        "INSERT INTO mesures (horodatage, valeur, unite) VALUES ('%s', %s, '%s');\n",
                        horodatage, valeurStr, unite
                );
                fw.write(sql);
            }

            System.out.println("✅ Export SQL terminé : " + file.getAbsolutePath());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    public void button_transfere(ActionEvent actionEvent) {
        if (capteurSelectionne != null) {
            transfere();
        }
    }

    private void jouerSonAlerte() {
        try {
            File soundFile = new File("src/main/resources/sound/alert.wav");

            Clip clip = AudioSystem.getClip();
            clip.open(AudioSystem.getAudioInputStream(soundFile));
            clip.start();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}


