module com.example.rozrahunok_yakosti_povitra {
    requires javafx.controls;
    requires javafx.fxml;
    requires itextpdf;

    opens com.example.rozrahunok_yakosti_povitra to javafx.fxml;
    exports com.example.rozrahunok_yakosti_povitra;
    exports Calculate;
    opens Calculate to javafx.fxml;
}