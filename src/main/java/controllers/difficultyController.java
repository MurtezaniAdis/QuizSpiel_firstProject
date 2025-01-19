package controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.stage.Stage;

import at.ac.quizmaker.gameplayController;


import java.io.IOException;

public class difficultyController {

    private static int questionCount; // Anzahl der Fragen basierend auf der Schwierigkeitsstufe

    @FXML
    private Button easyButton, mediumButton, hardButton;

    @FXML
    private void selectEasy(ActionEvent event) {
        try {
            // Lade die Gameplay-FXML-Datei
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/at/ac/quizmaker/gameplay.fxml"));
            Parent root = loader.load();

            gameplayController controller = loader.getController();
            controller.setDifficulty(0);

            // Hole die aktuelle Stage und wechsle zur Gameplay-Szene
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();

            // Fehlerdialog anzeigen
            Alert alert = new Alert(Alert.AlertType.ERROR, "The gameplay page could not be loaded.", ButtonType.OK);
            alert.setTitle("error");
            alert.setHeaderText("Loading error");
            alert.showAndWait();
        }

    }

    @FXML
    private void selectMedium(ActionEvent event) {
        try {
            // Lade die Gameplay-FXML-Datei
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/at/ac/quizmaker/gameplay.fxml"));
            Parent root = loader.load();

            gameplayController controller = loader.getController();
            controller.setDifficulty(1);

            // Hole die aktuelle Stage und wechsle zur Gameplay-Szene
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();

            // Fehlerdialog anzeigen
            Alert alert = new Alert(Alert.AlertType.ERROR, "The gameplay page could not be loaded.", ButtonType.OK);
            alert.setTitle("error");
            alert.setHeaderText("Loading error");
            alert.showAndWait();
        }
    }

    @FXML
    private void selectHard(ActionEvent event) {
        try {
            // Lade die Gameplay-FXML-Datei
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/at/ac/quizmaker/gameplay.fxml"));
            Parent root = loader.load();

            gameplayController controller = loader.getController();
            controller.setDifficulty(2);

            // Hole die aktuelle Stage und wechsle zur Gameplay-Szene
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();

            // Fehlerdialog anzeigen
            Alert alert = new Alert(Alert.AlertType.ERROR, "The gameplay page could not be loaded.", ButtonType.OK);
            alert.setTitle("error");
            alert.setHeaderText("Loading error");
            alert.showAndWait();
        }
    }
/*
    private void goToGameplay() {
        try {
            // Lade das FXML-File und den zugehörigen Controller für das Gameplay
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/at/ac/quizmaker/gameplay.fxml"));

            // Setze den Controller für die Gameplay-Scene, wenn nötig
            loader.setController(new gameplayController()); // Optional, wenn du GameplayController initialisieren möchtest

            // Lade die root-Elemente der Szene
            Parent root = loader.load();

            // Hole die aktuelle Stage (das Fenster)
            Stage stage = (Stage) easyButton.getScene().getWindow(); // Ersetze easyButton mit einem UI-Element von dieser Seite

            // Setze die neue Szene (Gameplay)
            Scene scene = new Scene(root);
            stage.setScene(scene);

            // Stage anzeigen
            stage.show();
        } catch (IOException e) {
            e.printStackTrace(); // Fehlerbehandlung
        }
    }*/

    public static int getQuestionCount() {
        return questionCount; // Zugriff auf die Anzahl der Fragen
    }
}
