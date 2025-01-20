package controllers;

import at.ac.quizmaker.BackgroundMusic;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Optional;

public class startpageController {

    /**
     * to start the game
     * @param event -> buttonclick
     */
    @FXML
    private void startGame(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/at/ac/quizmaker/fxml-files/difficulty.fxml"));
            Parent root = loader.load();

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
     * adding a question to the JSON-File
     * @param event -> buttonclick
     */
    @FXML
    private void addQuestion(ActionEvent event) {
        try {
            // Passwortabfrage
            String passwort = "abc"; // Das vordefinierte Passwort

            TextInputDialog passwortDialog = new TextInputDialog();
            passwortDialog.setHeaderText("Enter password:");
            Optional<String> enteredPassword = passwortDialog.showAndWait();

            // Überprüfen, ob das eingegebene Passwort korrekt ist
            if (enteredPassword.isEmpty() || !enteredPassword.get().equals(passwort)) {
                showErrorDialog("Wrong password. No authorization to add new questions.");
                return; // Beende die Methode, wenn das Passwort falsch ist
            }

            // Titelabfrage für die Frage
            TextInputDialog titelDialog = new TextInputDialog();
            titelDialog.setHeaderText("Enter topic/category:");
            Optional<String> titel = titelDialog.showAndWait();

            // Eingabefelder für die Frage und Antworten erstellen
            TextInputDialog questionDialog = new TextInputDialog();
            questionDialog.setTitle("New Question");
            questionDialog.setHeaderText("Enter question:");
            Optional<String> question = questionDialog.showAndWait();

            if (!question.isPresent()) return;

            TextInputDialog answer1Dialog = new TextInputDialog();
            answer1Dialog.setHeaderText("Possible answer 1:");
            Optional<String> answer1 = answer1Dialog.showAndWait();

            TextInputDialog answer2Dialog = new TextInputDialog();
            answer2Dialog.setHeaderText("Possible answer 2:");
            Optional<String> answer2 = answer2Dialog.showAndWait();

            TextInputDialog answer3Dialog = new TextInputDialog();
            answer3Dialog.setHeaderText("Possible answer 3:");
            Optional<String> answer3 = answer3Dialog.showAndWait();

            TextInputDialog answer4Dialog = new TextInputDialog();
            answer4Dialog.setHeaderText("Possible answer 4:");
            Optional<String> answer4 = answer4Dialog.showAndWait();

            TextInputDialog correctAnswerDialog = new TextInputDialog();
            correctAnswerDialog.setHeaderText("Which answer is the correct one:");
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
            showErrorDialog("Error when adding the question.");
        }
    }


    /**
     * saving the question to the JSON-File
     * @param question
     * @param answers
     * @param correctAnswer
     * @param difficulty
     */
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

            showInfoDialog("Question added succesfully!");
        } catch (IOException e) {
            e.printStackTrace();
            showErrorDialog("Error when adding question.");
        }
    }

    private void showInfoDialog(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION, message, ButtonType.OK);
        alert.setTitle("Information");
        alert.setHeaderText(null);

        DialogPane dialogPane = alert.getDialogPane();
        dialogPane.getStylesheets().add(getClass().getResource("/at/ac/quizmaker/css-files/startpage.css").toExternalForm());
        dialogPane.getStyleClass().add("custom-alert");

        alert.showAndWait();
    }


    @FXML
    private Button musicToggleButton; // Reference to the toggle button in the FXML file

    @FXML
    public void toggleMusic() {
        BackgroundMusic music = BackgroundMusic.getInstance();
        if (music.isPlaying()) {
            music.pause();
            musicToggleButton.setText("OFF"); // Set the button text to "OFF"
        } else {
            music.play();
            musicToggleButton.setText("ON"); // Set the button text to "ON"
        }
    }



    private void showErrorDialog(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR, message, ButtonType.OK);
        alert.setTitle("Error");
        alert.setHeaderText(null);

        DialogPane dialogPane = alert.getDialogPane();
        dialogPane.getStylesheets().add(getClass().getResource("/at/ac/quizmaker/css-files/startpage.css").toExternalForm());
        dialogPane.getStyleClass().add("custom-alert");

        alert.showAndWait();
    }

    @FXML
    private void exitGame(ActionEvent event) {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.close();
    }
}
