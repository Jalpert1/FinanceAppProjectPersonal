package UserInfo;

import javafx.application.Application;

import javafx.fxml.FXMLLoader;
import javafx.scene.*;
import javafx.stage.*;

public class Launcher extends Application{

	@Override
	public void start(Stage PrimaryStage) {
		
		try {
			
			Parent root = FXMLLoader.load(getClass().getResource("UserProfile.fxml"));
			
			System.out.println("1) step 1");
			Scene scene = new Scene(root);
			
			PrimaryStage.setTitle("User Profile - Solo Sandbox");
			PrimaryStage.setScene(scene);
		
			PrimaryStage.show();
			
			
			
			System.out.println("Should show now!");
			
		} catch(Exception ev) {
			System.err.println("CRITICAL: Failed to load UserProfile.fxml");
			ev.printStackTrace();
		}
	}
	
	public static void main(String[] args) {
		System.out.println("launching");
		launch(args);
	}
}