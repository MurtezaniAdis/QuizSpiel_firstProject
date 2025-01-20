package at.ac.quizmaker;

import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

import java.io.File;

/**
 * Singleton class to handle background music.
 */
public class BackgroundMusic {
    private static BackgroundMusic instance;
    private MediaPlayer mediaPlayer;

    // Private constructor to prevent direct instantiation
    private BackgroundMusic() {
        String musicFilePath = "src/main/resources/at/ac/quizmaker/To Be Free.mp3";
        try {
            Media media = new Media(new File(musicFilePath).toURI().toString());
            mediaPlayer = new MediaPlayer(media);
            mediaPlayer.setCycleCount(MediaPlayer.INDEFINITE); // Loop the music
        } catch (Exception e) {
            System.err.println("Failed to load background music: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Get the singleton instance
    public static BackgroundMusic getInstance() {
        if (instance == null) {
            instance = new BackgroundMusic();
        }
        return instance;
    }

    // Play the music
    public void play() {
        if (mediaPlayer != null) {
            mediaPlayer.play();
        }
    }

    // Pause the music
    public void pause() {
        if (mediaPlayer != null) {
            mediaPlayer.pause();
        }
    }

    // Check if music is currently playing
    public boolean isPlaying() {
        return mediaPlayer != null && mediaPlayer.getStatus() == MediaPlayer.Status.PLAYING;
    }
}
