package com.pulsehms;

import com.pulsehms.shared.util.SceneNavigator;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource(SceneNavigator.TESTING)
        );
        Parent root = loader.load();
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.setTitle("Testing");
        stage.sizeToScene();
        stage.show();
        SceneNavigator.setInitialScene(SceneNavigator.TESTING);
    }
}