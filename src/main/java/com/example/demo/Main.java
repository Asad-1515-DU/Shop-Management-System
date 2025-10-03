package com.example.demo;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class Main extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("/com/example/demo/login-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 1000, 800);
        stage.setTitle("Login");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        // Strategy pattern demo
        com.example.demo.patterns.strategy.ActionContext context = new com.example.demo.patterns.strategy.ActionContext();
        context.setStrategy(new com.example.demo.patterns.strategy.DownloadStrategy());
        context.executeStrategy(); // prints "Download successful"
        context.setStrategy(new com.example.demo.patterns.strategy.PrintStrategy());
        context.executeStrategy(); // prints "Print successful"
        context.setStrategy(new com.example.demo.patterns.strategy.EmailStrategy());
        context.executeStrategy(); // prints "Email successful"

        launch();
    }
}
