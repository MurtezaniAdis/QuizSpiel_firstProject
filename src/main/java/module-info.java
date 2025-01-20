module at.ac.quizmaker {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;
    requires com.google.gson;
    opens at.ac.quizmaker to com.google.gson, javafx.fxml;
    requires org.json;
    requires javafx.media;


    exports at.ac.quizmaker;
    exports controllers;
    opens controllers to javafx.fxml;
}