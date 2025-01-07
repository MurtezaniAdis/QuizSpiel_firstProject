package at.ac.quizmaker;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

import java.awt.*;
import java.io.IOException;
import java.io.Serial;

public class gameplayController {

    @FXML
    private Label questionTitle;
    @FXML
    private Label questionText;
    @FXML
    private HBox hBoxAB;
    @FXML
    private HBox hBoxCD;

    @FXML
    private Label optionA;

    @FXML
    private Label optionB;

    @FXML
    private Label optionC;

    @FXML
    private Label optionD;

    public void goToResultpage(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("resultpage.fxml"));
        Stage stage = (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
        stage.setTitle("Resultpage");
        stage.setScene(new Scene(fxmlLoader.load()));
    }
}