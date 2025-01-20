package controllers;

import at.ac.quizmaker.BackgroundMusic;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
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
            stage.setTitle("Difficulty");
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();

            Alert alert = new Alert(Alert.AlertType.ERROR, "The difficulty page could not be loaded.", ButtonType.OK);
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
            String passwort = "abc";

            TextInputDialog passwortDialog = new TextInputDialog();
            passwortDialog.setHeaderText("Enter password:");
            Optional<String> enteredPassword = passwortDialog.showAndWait();

            if (enteredPassword.isEmpty() || !enteredPassword.get().equals(passwort)) {
                showErrorDialog("Wrong password. No authorization to add new questions.");
                return;
            }

            Dialog<ButtonType> dialog = new Dialog<>();
            dialog.setTitle("Add New Question");
            dialog.setHeaderText("Enter the question details:");

            //Layout für die Eingabefelder
            GridPane gridPane = new GridPane();
            gridPane.setHgap(10);
            gridPane.setVgap(10);
            gridPane.setPadding(new Insets(20, 150, 10, 10));


            //Textfelder werden erstellt
            TextField titelField = new TextField();
            titelField.setPromptText("Topic/Category");

            TextField questionField = new TextField();
            questionField.setPromptText("Question");

            TextField answer1Field = new TextField();
            answer1Field.setPromptText("Answer 1");

            TextField answer2Field = new TextField();
            answer2Field.setPromptText("Answer 2");

            TextField answer3Field = new TextField();
            answer3Field.setPromptText("Answer 3");

            TextField answer4Field = new TextField();
            answer4Field.setPromptText("Answer 4");

            TextField correctAnswerField = new TextField();
            correctAnswerField.setPromptText("Correct Answer (1-4)");

            //Eingabefelder mit Layout (Label) und Gridpane
            gridPane.add(new Label("Topic/Category:"), 0, 0);
            gridPane.add(titelField, 1, 0);
            gridPane.add(new Label("Question:"), 0, 1);
            gridPane.add(questionField, 1, 1);
            gridPane.add(new Label("Answer 1:"), 0, 2);
            gridPane.add(answer1Field, 1, 2);
            gridPane.add(new Label("Answer 2:"), 0, 3);
            gridPane.add(answer2Field, 1, 3);
            gridPane.add(new Label("Answer 3:"), 0, 4);
            gridPane.add(answer3Field, 1, 4);
            gridPane.add(new Label("Answer 4:"), 0, 5);
            gridPane.add(answer4Field, 1, 5);
            gridPane.add(new Label("Correct Answer (1-4):"), 0, 6);
            gridPane.add(correctAnswerField, 1, 6);

            dialog.getDialogPane().setContent(gridPane);

            dialog.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

            Optional<ButtonType> result = dialog.showAndWait();
            if (result.isPresent() && result.get() == ButtonType.OK) {

                String titel = titelField.getText();
                String question = questionField.getText();
                String answer1 = answer1Field.getText();
                String answer2 = answer2Field.getText();
                String answer3 = answer3Field.getText();
                String answer4 = answer4Field.getText();
                int correctAnswer;

                try {
                    correctAnswer = Integer.parseInt(correctAnswerField.getText());
                    if (correctAnswer < 1 || correctAnswer > 4) {
                        throw new NumberFormatException();
                    }
                } catch (NumberFormatException e) {
                    showErrorDialog("Correct answer must be a number between 1 and 4.");
                    return;
                }

                saveQuestionToJson(
                        question,
                        new String[]{answer1, answer2, answer3, answer4},
                        correctAnswer - 1,
                        titel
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
     * @param titel
     */
    private void saveQuestionToJson(String question, String[] answers, int correctAnswer, String titel) {
        try {
            String filePath = "src/main/resources/questions.json";
            JSONArray questionsArray;

            if (Files.exists(Paths.get(filePath))) {
                String jsonString = new String(Files.readAllBytes(Paths.get(filePath)));
                questionsArray = new JSONArray(jsonString);
            } else {
                questionsArray = new JSONArray();
            }

            JSONObject newQuestion = new JSONObject();
            newQuestion.put("titel", titel);
            newQuestion.put("frage", question);
            newQuestion.put("antworten", new JSONArray(answers));
            newQuestion.put("richtigeAntwort", (correctAnswer - 1) );


            questionsArray.put(newQuestion);

            try (FileWriter file = new FileWriter(filePath)) {
                file.write(questionsArray.toString(4));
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
