package fxmlui;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import fxmlui.table.*;

public class Main extends Application {

	@Override
	public void start(Stage stage) throws Exception {
		try {
			BorderPane bPane = new BorderPane();
			bPane.setCenter(new Label("Hello There"));
			
			Scene scene = new Scene(bPane, 600, 400);
			stage.setScene(scene);

			stage.setTitle("Main");
			stage.show();
			
			 showTableUI();
			
			
		}
		catch(Exception ex) {
			ex.printStackTrace();
			throw ex;
		}
		
	}
	
	void showTableUI() throws Exception {
		try {
			
			
			FXMLLoader mainLoader = new FXMLLoader(getClass().getResource("table/Customer.fxml"));

			Scene scene = new Scene(mainLoader.load());
			
			CustomerController cCont = mainLoader.getController();
			
			Stage stage = new Stage();

			stage.setScene(scene);

			stage.setTitle("Table");
			stage.show();
			
			System.out.println("I am here");
			
		}
		catch(Exception ex) {
			ex.printStackTrace();
			throw ex;
		}
		
	}
	
	
	public static void main(String[] args) {
		launch(args);

	}

}
