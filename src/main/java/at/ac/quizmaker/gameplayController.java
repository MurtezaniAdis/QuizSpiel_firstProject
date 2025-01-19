package at.ac.quizmaker;

import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import javafx.animation.PauseTransition;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.cell.TextFieldTableCell;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

import com.google.gson.Gson;
import com.google.gson.JsonIOException;
import javafx.util.Duration;

import javax.swing.text.TableView;
import java.io.*;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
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

    private int questionsCount = 10;

    List<Frage> questions = new ArrayList<>();
    List<Frage> chosenQuestions = new ArrayList<>();

    @FXML private Label changeQuestionButton;
    @FXML private Label fifty;

    @FXML private Label questionTitle;
    @FXML private Label questionText;

    @FXML private Label optionA;
    @FXML private Label optionB;
    @FXML private Label optionC;
    @FXML private Label optionD;

    @FXML private Label goToResultpage;

    private String rightAnswer = "Rot";

    private int count = 0;

    private int points = 0;

    /**
     * Sets the difficulty level and loads questions accordingly
     * @param difficulty
     */
    public void setDifficulty(int difficulty) {
        if(difficulty == 0){
            questionsCount = 5;
        }
        else if(difficulty == 1){
            questionsCount = 10;
        }
        else{
            questionsCount = 15;
        }

        questions = loadQuestionsFromJson();

        chosenQuestions = loadChosenQuestions();
        loadQuestionOnDisplay();
    }

    /**
     * Initializes the UI elements
     */
    public void initialize(){
        goToResultpage.setVisible(true);
        fifty.setVisible(true);
        changeQuestionButton.setVisible(true);
    }

    /**
     * Loads questions from JSON file
     * @return List<Frage>
     */
    private List<Frage> loadQuestionsFromJson() {
        Gson gson = new Gson();
        try (InputStream inputStream = JsonReader.class.getClassLoader().getResourceAsStream("questions.json")) {
            if (inputStream == null) {
                return null;
            }
            InputStreamReader reader = new InputStreamReader(inputStream);
            Type listType = new TypeToken<List<Frage>>(){}.getType();
            return gson.fromJson(reader, listType);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Selects random questions for the quiz
     * @return List<Frage>
     */
    private List<Frage> loadChosenQuestions() {
       List<Frage> temQuestions = new ArrayList<>(questions);
        Collections.shuffle(temQuestions);

        return temQuestions.subList(0, questionsCount);
    }

    /**
     * Displays the current question on screen
     */
    private void loadQuestionOnDisplay(){
        if(count >= chosenQuestions.size()){
            goToResultpage.setVisible(true);
        }
        else
        {
            optionA.setVisible(true);
            optionB.setVisible(true);
            optionC.setVisible(true);
            optionD.setVisible(true);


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


            Frage frage = chosenQuestions.get(count);
            questionTitle.setText((count + 1) + " of " + questionsCount + ": " + frage.getTitel());
            questionText.setText(frage.getFrage());
            optionA.setText(frage.getAntworten()[0]);
            optionB.setText(frage.getAntworten()[1]);
            optionC.setText(frage.getAntworten()[2]);
            optionD.setText(frage.getAntworten()[3]);
            rightAnswer = frage.getAntworten()[frage.getRichtigeAntwort()];
            count++;
        }
    }

    /**
     * 1.Joker: Changes the current question
     */
    public void changeQuestion(){
        List<Frage> remainingQuestions = new ArrayList<>(questions);
        remainingQuestions.removeAll(chosenQuestions);
        Collections.shuffle(remainingQuestions);

        chosenQuestions.add(remainingQuestions.getFirst());

        for(int i = 0 ; i < chosenQuestions.size(); i++){
            if(chosenQuestions.get(i).getFrage().equals(questionText.getText())){
                chosenQuestions.remove(i);
                break;
            }
        }

        count--;
        loadQuestionOnDisplay();
        changeQuestionButton.setVisible(false);
    }

    /**
     * 2.Joker: It removes two options, which are not the right answer.
     */
    public void useFifty(){
        int fiftyCount = 0;
        if(fiftyCount < 2 && !optionA.getText().equals(rightAnswer)){
            optionA.setVisible(false);
            fiftyCount++;
        }
        if(fiftyCount < 2 && !optionB.getText().equals(rightAnswer)){
            optionB.setVisible(false);
            fiftyCount++;
        }
        if(fiftyCount < 2 && !optionC.getText().equals(rightAnswer)){
            optionC.setVisible(false);
            fiftyCount++;
        }
        if(fiftyCount < 2 && !optionD.getText().equals(rightAnswer)){
            optionD.setVisible(false);
        }
        fifty.setVisible(false);
    }

    /**
     * Checks if the selected answer is correct
     * @param event
     */
    @FXML
    public void checkAnswer(MouseEvent event) {
        Label chosenAnswer = (Label) event.getSource();
        optionA.setOnMouseClicked(null);
        optionB.setOnMouseClicked(null);
        optionC.setOnMouseClicked(null);
        optionD.setOnMouseClicked(null);
        if (chosenAnswer.getText().equals(rightAnswer)) {
            points += 1000;
            chosenAnswer.getStyleClass().clear();
            chosenAnswer.getStyleClass().add("rightAnswer");
        }
        else{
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

    /**
     * Navigates to the result page
     * @param actionEvent
     * @throws IOException
     */
    public void goToResultpage(MouseEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("resultpage.fxml"));
        Stage stage = (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
        Scene scene = new Scene(fxmlLoader.load());

        resultpageController controller = fxmlLoader.getController();
        controller.displayResult(points);

        stage.setTitle("Resultpage");
        stage.setScene(scene);
    }
}