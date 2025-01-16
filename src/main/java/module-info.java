module at.ac.quizmaker {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;
    requires com.google.gson;
    requires org.json;


    opens at.ac.quizmaker to javafx.fxml;
    exports at.ac.quizmaker;
    exports controllers;
    opens controllers to javafx.fxml;
}