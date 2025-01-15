package at.ac.quizmaker;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

import java.io.IOException;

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

    @FXML
    private Label chosenAnswer;

    private String rightAnswer = "Rot";

    @FXML
    public void checkAnswer(MouseEvent event) {
        Label chosenAnswer = (Label) event.getSource();
        System.out.println(chosenAnswer.getText());
        optionA.setOnMouseClicked(null);
        optionB.setOnMouseClicked(null);
        optionC.setOnMouseClicked(null);
        optionD.setOnMouseClicked(null);
        if (chosenAnswer.getText().equals(rightAnswer)) {
            System.out.println("Its right answer");
            chosenAnswer.getStyleClass().clear();
            chosenAnswer.getStyleClass().add("rightAnswer");
        }
        else{
            System.out.println("Its wrong answer");
            chosenAnswer.getStyleClass().clear();
            chosenAnswer.getStyleClass().add("wrongAnswer");
            if (optionA.getText().equals(rightAnswer)) {
                optionA.getStyleClass().clear();
                optionA.getStyleClass().add("rightAnswer");
            }
            else if (optionB.getText().equals(rightAnswer)) {
                optionB.getStyleClass().clear();
                optionB.getStyleClass().add("rightAnswer");
            }
            else if (optionC.getText().equals(rightAnswer)) {
                optionC.getStyleClass().clear();
                optionC.getStyleClass().add("rightAnswer");
            }
            else{
                optionD.getStyleClass().clear();
                optionD.getStyleClass().add("rightAnswer");
            }
        }

    }

    public void goToResultpage(MouseEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("resultpage.fxml"));
        Stage stage = (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
        stage.setTitle("Resultpage");
        stage.setScene(new Scene(fxmlLoader.load()));
    }


}