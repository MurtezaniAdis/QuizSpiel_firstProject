module at.ac.quizmaker {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;
    requires com.google.gson;


    opens at.ac.quizmaker to javafx.fxml;
    exports at.ac.quizmaker;
}