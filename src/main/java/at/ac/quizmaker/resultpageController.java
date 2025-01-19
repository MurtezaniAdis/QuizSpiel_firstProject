package at.ac.quizmaker;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.io.IOException;

public class resultpageController {
    @FXML
    private Label resultText;
    @FXML
    private Label gameOverText1;
    @FXML
    private Label gameOverText2;

    /**
     * Update the result page based on the points.
     * @param points Number of points scored.
     */
    public void displayResult(int points) {
        String secondWord;
        String firstWord;

        // Determine the result based on points
        if (points == 10000) {
            firstWord = "YOU";
            secondWord = "WIN";
            //gameOverText1.setStyle("-fx-text-fill: lime;"); // Green for "YOU"
            //gameOverText2.setStyle("-fx-text-fill: lime;"); // Green for "WIN"
        } else if (points >= 6000 && points < 10000) {
            firstWord = "NOT";
            secondWord = "BAD";
            //gameOverText1.setStyle("-fx-font-size: 90px; -fx-font-weight: bold; -fx-text-fill: red");
            //gameOverText2.setStyle("-fx-text-fill: yellow;"); // Yellow for "BAD"
        } else {
            firstWord = "YOU";
            secondWord = "LOSE";
            gameOverText1.setStyle("-fx-font-size: 90px; -fx-font-weight: bold; -fx-text-fill: yellow");
            gameOverText2.setStyle("-fx-font-size: 90px; -fx-font-weight: bold; -fx-text-fill: yellow");
        }

        // Update the labels
        gameOverText1.setText(firstWord);
        gameOverText2.setText(secondWord);
        resultText.setText("You scored " + points + " coins!");
    }

    @FXML
    public void goToStartpage(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("startpage.fxml"));
        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        stage.setTitle("Startpage");
        stage.setScene(new Scene(fxmlLoader.load()));
    }
}
