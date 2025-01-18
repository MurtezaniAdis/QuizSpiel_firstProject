package controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TextInputDialog;
import javafx.stage.Stage;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Optional;

public class startpageController {

    @FXML
    private void startGame(ActionEvent event) {
        try {
            // Lade die Gameplay-FXML-Datei
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/at/ac/quizmaker/gameplay.fxml"));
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

    @FXML
    private void addQuestion(ActionEvent event) {
        try {
            // Passwortabfrage
            String passwort = "abc"; // Das vordefinierte Passwort

            TextInputDialog passwortDialog = new TextInputDialog();
            passwortDialog.setHeaderText("Gib das Passwort ein:");
            Optional<String> enteredPassword = passwortDialog.showAndWait();

            // Überprüfen, ob das eingegebene Passwort korrekt ist
            if (enteredPassword.isEmpty() || !enteredPassword.get().equals(passwort)) {
                showErrorDialog("Falsches Passwort. Du hast nicht die Berechtigung, eine neue Frage hinzuzufügen.");
                return; // Beende die Methode, wenn das Passwort falsch ist
            }

            // Titelabfrage für die Frage
            TextInputDialog titelDialog = new TextInputDialog();
            titelDialog.setHeaderText("Gib ein Titel ein:");
            Optional<String> titel = titelDialog.showAndWait();

            // Eingabefelder für die Frage und Antworten erstellen
            TextInputDialog questionDialog = new TextInputDialog();
            questionDialog.setTitle("Neue Frage hinzufügen");
            questionDialog.setHeaderText("Frage eingeben:");
            Optional<String> question = questionDialog.showAndWait();

            if (!question.isPresent()) return;

            TextInputDialog answer1Dialog = new TextInputDialog();
            answer1Dialog.setHeaderText("Antwort 1 eingeben:");
            Optional<String> answer1 = answer1Dialog.showAndWait();

            TextInputDialog answer2Dialog = new TextInputDialog();
            answer2Dialog.setHeaderText("Antwort 2 eingeben:");
            Optional<String> answer2 = answer2Dialog.showAndWait();

            TextInputDialog answer3Dialog = new TextInputDialog();
            answer3Dialog.setHeaderText("Antwort 3 eingeben:");
            Optional<String> answer3 = answer3Dialog.showAndWait();

            TextInputDialog answer4Dialog = new TextInputDialog();
            answer4Dialog.setHeaderText("Antwort 4 eingeben:");
            Optional<String> answer4 = answer4Dialog.showAndWait();

            TextInputDialog correctAnswerDialog = new TextInputDialog();
            correctAnswerDialog.setHeaderText("Nummer der richtigen Antwort (1-4) eingeben:");
            Optional<String> correctAnswer = correctAnswerDialog.showAndWait();

            if (question.isPresent() && answer1.isPresent() && answer2.isPresent() && answer3.isPresent() &&
                    answer4.isPresent() && correctAnswer.isPresent() && titel.isPresent()) {

                saveQuestionToJson(
                        question.get(),
                        new String[]{answer1.get(), answer2.get(), answer3.get(), answer4.get()},
                        Integer.parseInt(correctAnswer.get()),
                        titel.get()
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
            showErrorDialog("Fehler beim Hinzufügen der Frage.");
        }
    }


    private void saveQuestionToJson(String question, String[] answers, int correctAnswer, String difficulty) {
        try {
            String filePath = "src/main/resources/questions.json";
            JSONArray questionsArray;

            // Lade bestehende Fragen oder erstelle ein neues JSON-Array
            if (Files.exists(Paths.get(filePath))) {
                String jsonString = new String(Files.readAllBytes(Paths.get(filePath)));
                questionsArray = new JSONArray(jsonString);
            } else {
                questionsArray = new JSONArray();
            }

            // Neue Frage hinzufügen
            JSONObject newQuestion = new JSONObject();
            newQuestion.put("titel", difficulty);
            newQuestion.put("frage", question);
            newQuestion.put("antworten", new JSONArray(answers));
            newQuestion.put("richtigeAntwort", (correctAnswer - 1) );


            questionsArray.put(newQuestion);

            // JSON-Datei speichern
            try (FileWriter file = new FileWriter(filePath)) {
                file.write(questionsArray.toString(4)); // Formatierter JSON-Output
            }

            showInfoDialog("Frage erfolgreich hinzugefügt!");
        } catch (IOException e) {
            e.printStackTrace();
            showErrorDialog("Fehler beim Speichern der Frage.");
        }
    }

    private void showInfoDialog(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION, message, ButtonType.OK);
        alert.setTitle("Information");
        alert.setHeaderText(null);
        alert.showAndWait();
    }

    private void showErrorDialog(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR, message, ButtonType.OK);
        alert.setTitle("Fehler");
        alert.setHeaderText(null);
        alert.showAndWait();
    }

    @FXML
    private void exitGame(ActionEvent event) {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.close();
    }
}
