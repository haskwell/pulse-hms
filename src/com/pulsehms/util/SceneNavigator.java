package com.pulsehms.util;

import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class SceneNavigator {
    public static final String BASE_PATH = "/com/pulsehms/ui/";

    public static void switchTo(String fxml, String title, Node node){
        try{
            FXMLLoader loader = new FXMLLoader(SceneNavigator.class.getResource(BASE_PATH + fxml));
            Parent root = loader.load();
            Stage stage = (Stage) node.getScene().getWindow();
            stage.setScene(new Scene(root, 640, 400));
            stage.setTitle(title);
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }

}
