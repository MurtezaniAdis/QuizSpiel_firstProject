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
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.IOException;

/**
 * Controller for the Result Page.
 * Manages the result display, animations, transitions, and sound effects.
 */
public class resultpageController {

    // Fields
    private final ButtonSound buttonSound = new ButtonSound(); // Sound utility for button click

    @FXML
    private Button myButton;
    @FXML
    private ImageView coinImage;
    @FXML
    private Label resultText;
    @FXML
    private Label gameOverText1;
    @FXML
    private Label gameOverText2;
    @FXML
    private Button musicToggleButton;

    /**
     * Initializes the Result Page.
     * Sets up fonts, animations, and other configurations.
     */
    @FXML
    public void initialize() {
        // Attach click sound to the button
        myButton.setOnAction(this::handleButtonClick);

        // Add visual effects and animations
        addHaloEffect();
        addPulsingEffect();

        // Load and set the coin image
        loadCoinImage();
    }

    /**
     * Toggles background music on or off.
     */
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


    /**
     * Loads a custom font and applies it to the result labels.
     */
    private void loadCustomFont() {
        Font zeroHourFont = Font.loadFont(getClass().getResourceAsStream("/at/ac/quizmaker/fonts/ZeroHour.ttf"), 90);
        if (zeroHourFont != null) {
            gameOverText1.setFont(zeroHourFont);
            gameOverText2.setFont(zeroHourFont);
        } else {
            System.err.println("Failed to load custom font: Zero Hour");
        }
    }

    /**
     * Loads the coin image and configures its alignment and margin.
     */
    private void loadCoinImage() {
        if (coinImage == null) {
            System.err.println("coinImage is null");
            return;
        }

        try {
            coinImage.setImage(new Image(getClass().getResource("/at/ac/quizmaker/sonstiges/coin.png").toExternalForm()));
            System.out.println("Coin image loaded successfully");
        } catch (Exception e) {
            System.err.println("Failed to load coin image: " + e.getMessage());
            e.printStackTrace();
        }

        // Align and position the coin image
        StackPane.setAlignment(coinImage, Pos.BOTTOM_CENTER);
        StackPane.setMargin(coinImage, new Insets(0, 0, 50, 0)); // 50px from the bottom
    }

    /**
     * Adds a glowing halo effect around the coin image.
     */
    private void addHaloEffect() {
        DropShadow halo = new DropShadow();
        halo.setColor(Color.GOLD); // Halo color
        halo.setRadius(50);       // Size of the halo
        halo.setSpread(0.6);      // Intensity of the halo
        coinImage.setEffect(halo);
    }

    /**
     * Adds a pulsing animation to the coin image.
     */
    private void addPulsingEffect() {
        ScaleTransition scaleTransition = new ScaleTransition(Duration.seconds(1), coinImage);
        scaleTransition.setFromX(1.0); // Start at normal size
        scaleTransition.setFromY(1.0);
        scaleTransition.setToX(1.1);   // Scale up to 110%
        scaleTransition.setToY(1.1);
        scaleTransition.setAutoReverse(true); // Scale back down
        scaleTransition.setCycleCount(ScaleTransition.INDEFINITE); // Repeat indefinitely
        scaleTransition.play();
    }

    /**
     * Handles the button click event.
     * Plays a sound and transitions to the start page.
     *
     * @param event The button click event.
     */
    @FXML
    public void handleButtonClick(ActionEvent event) {
        // Play the sound
        new Thread(() -> buttonSound.playSound("src/main/resources/at/ac/quizmaker/button-click.wav")).start();

        // Delay the transition to allow the sound to play
        Timeline timeline = new Timeline(new KeyFrame(Duration.seconds(1), e -> goToStartpage(event)));
        timeline.setCycleCount(1);
        timeline.play();
    }

    /**
     * Displays the result based on the percentage of correct answers.
     *
     * @param points        The number of points scored.
     * @param questionCount The total number of questions (depends on difficulty level).
     */
    public void displayResult(int points, int questionCount) {
        String firstWord;
        String secondWord;

        int maxPoints = questionCount * 1000;
        double percentage = ((double) points / maxPoints) * 100;

        // Determine the text based on the percentage
        if (percentage == 100) {
            firstWord = "YOU";
            secondWord = "WON";
        } else if (percentage >= 60) {
            firstWord = "NOT";
            secondWord = "BAD";
        } else {
            firstWord = "YOU";
            secondWord = "LOST";
        }

        // Update the labels
        gameOverText1.setText(firstWord);
        gameOverText2.setText(secondWord);
        resultText.setText(points + "/" + maxPoints);
    }

    /**
     * Transitions to the Start Page.
     *
     * @param actionEvent The button click event.
     */
    @FXML
    public void goToStartpage(ActionEvent actionEvent) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/at/ac/quizmaker/fxml-files/startpage.fxml"));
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
