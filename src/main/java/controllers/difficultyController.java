package controllers;

import at.ac.quizmaker.BackgroundMusic;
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

    /**
     * for the easy difficulty rating
     * @param event
     */
    @FXML
    private void selectEasy(ActionEvent event) {
        try {
            // Lade die Gameplay-FXML-Datei
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/at/ac/quizmaker/fxml-files/gameplay.fxml"));
            Parent root = loader.load();

            gameplayController controller = loader.getController();
            controller.setDifficulty(0);

            // Hole die aktuelle Stage und wechsle zur Gameplay-Szene
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setTitle("Gameplay");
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

    /**
     * for the medium difficulty rating
     * @param event
     */
    @FXML
    private void selectMedium(ActionEvent event) {
        try {
            // Lade die Gameplay-FXML-Datei
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/at/ac/quizmaker/fxml-files/gameplay.fxml"));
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

    /**
     * for the hard difficulty rating
     * @param event
     */
    @FXML
    private void selectHard(ActionEvent event) {
        try {
            // Lade die Gameplay-FXML-Datei
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/at/ac/quizmaker/fxml-files/gameplay.fxml"));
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

    @FXML
    private Button musicToggleButton;

    @FXML
    public void toggleMusic() {
        BackgroundMusic music = BackgroundMusic.getInstance();
        if (music.isPlaying()) {
            music.pause();
            musicToggleButton.setText("OFF");
        } else {
            music.play();
            musicToggleButton.setText("ON");
        }
    }
}
