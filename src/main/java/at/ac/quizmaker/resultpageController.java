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
    private Label gameOverText;

    /**
     * Update the result page based on the points.
     * @param points Number of points scored.
     */
    public void displayResult(int points) {
        String message;

        // Determine the message based on the points
        if (points == 10000) {
            message = "YOU WIN";
        } else if (points >= 6000 && points <10000) {
            message = "NOT BAD";
        } else {
            message = "YOU LOSE";
        }

        // Update the UI elements
        gameOverText.setText(message);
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
