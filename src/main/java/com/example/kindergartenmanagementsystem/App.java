package com.example.kindergartenmanagementsystem;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class App extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("/com/example/kindergartenmanagementsystem/student-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 900, 700);
        
        stage.setTitle("Aulad Kindergarten (Muhammad Zahin)");
        stage.setScene(scene);
        
        // Set minimum window size
        stage.setMinWidth(800);
        stage.setMinHeight(600);
        
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}