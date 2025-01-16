package at.ac.quizmaker;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.io.IOException;

public class gameplayController {
    @FXML
    private Label welcomeText;

    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Wer wird Millionär?");
    }

    public void goToResultpage(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("resultpage.fxml"));
        Stage stage = (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
        stage.setTitle("Resultpage");
        stage.setScene(new Scene(fxmlLoader.load()));
    }
}
/*
EXAMPLE CODE FORM CHATGPT TO PASS THE POINTS FROM gameplayController to resultpageController
public class gameplayController {

    //test
    private int points = 1000;

    @FXML
    private Label welcomeText;

    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Wer wird Millionär?");
    }

    public void goToResultpage(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("resultpage.fxml"));
        Scene scene = new Scene(fxmlLoader.load());

        // Access the resultpageController to pass the points
        resultpageController controller = fxmlLoader.getController();
        controller.displayResult(points); // Pass the points dynamically

        // Switch to the result page
        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        stage.setTitle("Resultpage");
        stage.setScene(scene);
    }
 */