package at.ac.quizmaker;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import java.io.File;
import java.io.IOException;

public class ButtonSound {

    /**
     * Plays a sound effect from a specified file.
     * @param filePath Path to the sound file (e.g., .wav format).
     */
    public void playSound(String filePath) {
        try {
            // Load the sound file
            File soundFile = new File(filePath);
            if (!soundFile.exists()) {
                System.out.println("Sound file not found: " + filePath);
                return;
            }

            // Create an audio stream
            AudioInputStream audioInput = AudioSystem.getAudioInputStream(soundFile);

            // Get a sound clip resource
            Clip clip = AudioSystem.getClip();
            clip.open(audioInput); // Open the audio stream
            clip.start(); // Play the sound
        } catch (Exception e) {
            System.err.println("Error playing sound: " + e.getMessage());
            e.printStackTrace();
        }
    }
}

