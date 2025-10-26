package com.example;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * JavaFX App
 */
public class App extends Application {

    private static Scene scene;

    @Override
    public void start(Stage primaryStage) throws IOException {
        Image image = new Image("src\\main\\Assets\\hello-world.jpg");
        ImageView imageView = new ImageView(image);
        imageView.setFitHeight(100);
        imageView.setFitWidth(100);
        imageView.setVisible(false);
        // Create View button with lambda function
        Button viewButton = new Button("View");
        viewButton.setOnAction(e -> {
            imageView.setVisible(true); // Make image visible
        });

        // Create Hide button with lambda function
        Button hideButton = new Button("Hide");
        hideButton.setOnAction(e -> {
            imageView.setVisible(false); // Make image invisible
        });
        // Create Exit button with lambda function
        Button exitButton = new Button("Exit");
        exitButton.setOnAction(e -> {
            primaryStage.close(); // Close the window
        });
        // Create VBox layout with all elements
        VBox layout = new VBox();
        layout.getChildren().addAll(imageView, viewButton, hideButton, exitButton);

        scene = new Scene(layout, 640, 480);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    static void setRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML(fxml));
    }

    private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource(fxml + ".fxml"));
        return fxmlLoader.load();
    }

    public static void main(String[] args) {
        launch();
    }

}