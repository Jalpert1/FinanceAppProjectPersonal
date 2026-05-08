package teamproject;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

public class MainProject extends Application {
    @Override
    public void start(Stage primaryStage) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/teamproject/login/Login.fxml"));
            
            Scene scene = new Scene(root);       
            primaryStage.setTitle("LoanTracker - Login");
            
            Image icon = new Image(getClass().getResourceAsStream("/teamproject/bills.png"));
            primaryStage.getIcons().add(icon);
            
            primaryStage.setScene(scene);
            primaryStage.show();
            
        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}