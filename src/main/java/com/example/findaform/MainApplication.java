package com.example.findaform;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class MainApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        System.out.println(getClass());
        Parent root = FXMLLoader.load(getClass().getResource("/com/example/findaform/hello-view.fxml"));
        stage.setTitle("Cap & Gown Measurement Registration");
        stage.setScene(new Scene(root, 465, 700));
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}