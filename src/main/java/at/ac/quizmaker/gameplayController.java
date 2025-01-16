package at.ac.quizmaker;

import com.google.gson.reflect.TypeToken;
import javafx.animation.PauseTransition;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

import com.google.gson.Gson;                // zum parsen der JSON-Files
import com.google.gson.JsonIOException;
import javafx.util.Duration;

import java.io.*;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class gameplayController {

    public class Frage {
        private String titel;
        private String frage;
        private String[] antworten;
        private int richtigeAntwort;

        public Frage(String titel, String frage, String[] antworten, int richtigeAntwort) {
            this.titel = titel;
            this.frage = frage;
            this.antworten = antworten;
            this.richtigeAntwort = richtigeAntwort;
        }

        public String getTitel() {return titel;}

        public String getFrage() {
            return frage;
        }

        public String[] getAntworten() {
            return antworten;
        }

        public int getRichtigeAntwort() {
            return richtigeAntwort;
        }
    }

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
    private Label goToResultpage;

    @FXML
    private Label chosenAnswer;

    private String rightAnswer = "Rot";

    private int count = 0;

    List<Frage> questions = new ArrayList<>();

    public void initialize(){
        Frage frage = new Frage("Hauptstadtwissen", "Was ist die Hauptstadt von Kanada?", new String[]{"Toronto", "Ottawa", "Vancouver", "Montreal"}, 1);
        questions.add(frage);
        frage = new Frage("Mathematisches Rätsel", "Wie viel ist 12×8?", new String[]{"80", "96", "108", "88"}, 1);
        questions.add(frage);
        frage = new Frage("Technik & Erfindungen", "Wer gilt als Erfinder des Telefons?", new String[]{"Nikola Tesla", "Alexander Graham Bell", "Thomas Edison", "Montreal"}, 1);
        questions.add(frage);
        frage = new Frage("Biologie & Natur", "Welches Säugetier kann als einziges fliegen?", new String[]{"Fledermaus", "Flughörnchen", "Kolibri", "Känguru"}, 0);
        questions.add(frage);
        frage = new Frage("Film & Popkultur", "In welchem Jahr wurde der erste „Harry Potter“-Film veröffentlicht?", new String[]{"1999", "2001", "2003", "2005"}, 1);
        questions.add(frage);

        for (Frage temfrage : questions) {
            System.out.println(temfrage.getFrage());
        }

        goToResultpage.setVisible(false);

        loadQuestionOnDisplay();


    }

    private void loadQuestionOnDisplay(){
        if(count >= questions.size()){
            goToResultpage.setVisible(true);
        }
        else
        {
        optionA.getStyleClass().clear();
        optionA.getStyleClass().add("option");
        optionA.setOnMouseClicked(this::checkAnswer);

        optionB.getStyleClass().clear();
        optionB.getStyleClass().add("option");
        optionB.setOnMouseClicked(this::checkAnswer);

        optionC.getStyleClass().clear();
        optionC.getStyleClass().add("option");
        optionC.setOnMouseClicked(this::checkAnswer);

        optionD.getStyleClass().clear();
        optionD.getStyleClass().add("option");
        optionD.setOnMouseClicked(this::checkAnswer);


        Frage frage = questions.get(count);
        questionTitle.setText(frage.getTitel());
        questionText.setText(frage.getFrage());
        optionA.setText(frage.getAntworten()[0]);
        optionB.setText(frage.getAntworten()[1]);
        optionC.setText(frage.getAntworten()[2]);
        optionD.setText(frage.getAntworten()[3]);
        rightAnswer = frage.getAntworten()[frage.getRichtigeAntwort()];
        count++;
        }
    }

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

        PauseTransition delay = new PauseTransition(Duration.seconds(3));
        delay.setOnFinished(delayEvent -> loadQuestionOnDisplay());
        delay.play();
    }

    public void goToResultpage(MouseEvent actionEvent) throws IOException {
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