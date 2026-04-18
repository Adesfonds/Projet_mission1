package com.example.demo.controller;

import com.example.demo.controller.DAO.capteurDAO;
import com.example.demo.model.Capteur;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.stage.Stage;
import javafx.scene.control.Alert;


import java.io.IOException;
import java.sql.Connection;

public class CapteurController {

    @FXML
    private ListView<Capteur> listcap;

    @FXML
    private Button btnOk;

    @FXML
    private TextArea textcapt;

    @FXML
    public void initialize() {
        Connection conn = ConnectionDB.dbConn();
        if (conn == null) {
            System.out.println("❌ Erreur de connexion DB");
            return;
        }
        System.out.println("✅ Connexion DB OK");

        textcapt.setEditable(false);

        ObservableList<Capteur> capteurs = FXCollections.observableArrayList(capteurDAO.getAllCapteurs(conn));
        listcap.setItems(capteurs);

        listcap.setCellFactory(lv -> new ListCell<Capteur>() {
            @Override
            protected void updateItem(Capteur cap, boolean empty) {
                super.updateItem(cap, empty);
                setText((empty || cap == null) ? null : cap.getId_capteur() + " - " + cap.getType_capteur());
            }
        });

        listcap.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) afficherDetailsCapteur(newSelection);
        });
    }

    @FXML
    public void bouton_capt(ActionEvent actionEvent) {
        Capteur capteurSelectionne = listcap.getSelectionModel().getSelectedItem();
        if (capteurSelectionne == null) {
            System.out.println("⚠️ Aucun capteur sélectionné !");
            return;
        }

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/demo/uti_mesure.fxml"));
            Parent root = loader.load();
            MesureController mesureController = loader.getController();
            mesureController.setCapteur(capteurSelectionne);

            Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void afficherDetailsCapteur(Capteur newSelection) {
        if (textcapt != null && newSelection != null) {
            textcapt.setText(
                    "Identifiant : " + newSelection.getId_capteur() + "\n" +
                            "Type : " + newSelection.getType_capteur() + "\n" +
                            "Modèle : " + newSelection.getModele_capteur() + "\n" +
                            "Fabricant : " + newSelection.getFabricant() + "\n" +
                            "Date de mise en service : " + newSelection.getDate_capteur()
            );
        }
    }



}
