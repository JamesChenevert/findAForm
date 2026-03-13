module com.example.findaform {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens com.example.findaform to javafx.fxml;
    exports com.example.findaform;
}