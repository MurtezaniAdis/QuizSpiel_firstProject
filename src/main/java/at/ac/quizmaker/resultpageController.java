package at.ac.quizmaker;

import javafx.animation.KeyFrame;
import javafx.animation.ScaleTransition;
import javafx.animation.Timeline;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.util.Duration;

import javafx.scene.control.Button;

import java.io.IOException;



public class resultpageController {

    private final ButtonSound buttonSound = new ButtonSound(); // Initialize the sound utility

    @FXML
    private Button myButton; // Reference to your button in the FXML file

    @FXML
    public void initialize() {
        // Attach the click sound to the button
        myButton.setOnAction(this::handleButtonClick);

        // Set the halo effect
        addHaloEffect();

        // Add the pulsing effect
        addPulsingEffect();
        System.out.println("Result Page Initialized");

        // Check if coinImage is null
        if (coinImage == null) {
            System.out.println("coinImage is null");
            return;
        }

        // Load the coin image
        try {
            coinImage.setImage(new Image(getClass().getResource("/at/ac/quizmaker/coin.png").toExternalForm()));
            System.out.println("Coin image loaded successfully");
        } catch (Exception e) {
            System.out.println("Failed to load coin image: " + e.getMessage());
            e.printStackTrace();
        }

        // Align the coin to the center-bottom of the rectangle
        StackPane.setAlignment(coinImage, Pos.BOTTOM_CENTER);

        // Add a margin to adjust the position if needed
        StackPane.setMargin(coinImage, new Insets(0, 0, 50, 0)); // 50px from the bottom

    }

    @FXML
    public void handleButtonClick(ActionEvent event) {
        // Play the sound
        new Thread(() -> buttonSound.playSound("src/main/resources/at/ac/quizmaker/button-click.wav")).start();

        // Delay the transition by 1 second (to allow sound to play)
        Timeline timeline = new Timeline(new KeyFrame(Duration.seconds(1), e -> goToStartpage(event)));
        timeline.setCycleCount(1);
        timeline.play();
    }



    public ImageView coinImage;
    @FXML
    private Label resultText;
    @FXML
    private Label gameOverText1;
    @FXML
    private Label gameOverText2;


    /**
     * Adds a glowing halo effect around the coin.
     */
    private void addHaloEffect() {
        DropShadow halo = new DropShadow();
        halo.setColor(Color.GOLD); // Halo color
        halo.setRadius(50);       // Size of the halo
        halo.setSpread(0.6);      // Intensity of the halo
        coinImage.setEffect(halo);
    }

    /**
     * Adds a pulsing effect to the coin.
     */
    private void addPulsingEffect() {
        ScaleTransition scaleTransition = new ScaleTransition(Duration.seconds(1), coinImage);
        scaleTransition.setFromX(1.0); // Start at normal size
        scaleTransition.setFromY(1.0);
        scaleTransition.setToX(1.1);   // Scale up to 120%
        scaleTransition.setToY(1.1);
        scaleTransition.setAutoReverse(true); // Scale back down
        scaleTransition.setCycleCount(ScaleTransition.INDEFINITE); // Repeat forever
        scaleTransition.play();
    }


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
        resultText.setText("YOU GOT " + points + " COINS");
    }

    @FXML
    public void goToStartpage(ActionEvent actionEvent) {
        try {
            System.out.println("Attempting to load startpage.fxml...");
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("startpage.fxml"));
            Scene startPageScene = new Scene(fxmlLoader.load());

            Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
            stage.setTitle("Start Page");
            stage.setScene(startPageScene);

            System.out.println("Transition to Start Page successful.");
        } catch (IOException e) {
            System.err.println("Failed to load startpage.fxml: " + e.getMessage());
            e.printStackTrace();
        }
    }

}
