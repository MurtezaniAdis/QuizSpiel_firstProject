package controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.stage.Stage;

import java.io.IOException;

public class startpageController {

    @FXML
    private void startGame(ActionEvent event) {
        try {
            // Lade die Gameplay-FXML-Datei
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/at/ac/quizmaker/startpage.fxml"));
            Parent root = loader.load();
    
            // Hole die aktuelle Stage und wechsle zur Gameplay-Szene
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
            // Fehlerdialog anzeigen
            Alert alert = new Alert(Alert.AlertType.ERROR, "Die Gameplay-Seite konnte nicht geladen werden.", ButtonType.OK);
            alert.setTitle("Fehler");
            alert.setHeaderText("Ladefehler");
            alert.showAndWait();
        }
    }
/*
    @FXML
    private void showInstructions(ActionEvent event) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION,
                "Antworten Sie auf die Fragen, um die Millionen zu gewinnen!\n" +
                        "Nutzen Sie die Joker, wenn Sie Hilfe benötigen.\n" +
                        "Viel Glück!",
                ButtonType.OK);
        alert.setTitle("Anweisungen");
        alert.setHeaderText("Spielanleitung");
        alert.showAndWait();
    }
*/
    @FXML
    private void exitGame(ActionEvent event) {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.close();
    }
}
