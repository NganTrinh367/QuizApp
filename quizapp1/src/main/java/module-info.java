module com.tkn.quizapp1 {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.tkn.quizapp1 to javafx.fxml;
    exports com.tkn.quizapp1;
}
