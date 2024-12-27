module at.ac.quizmaker {
    requires javafx.controls;
    requires javafx.fxml;


    opens at.ac.quizmaker to javafx.fxml;
    exports at.ac.quizmaker;
}