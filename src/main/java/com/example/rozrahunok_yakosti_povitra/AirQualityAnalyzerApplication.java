package com.example.rozrahunok_yakosti_povitra;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

import java.io.IOException;

public class AirQualityAnalyzerApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        String iconPath = "air-quality.ico";
        Image icon = new Image(iconPath);
        stage.getIcons().add(icon);
        FXMLLoader fxmlLoader = new FXMLLoader (AirQualityAnalyzerApplication.class.getResource("RYP.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 650, 460);
        stage.setTitle("Air Analysis");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }

}