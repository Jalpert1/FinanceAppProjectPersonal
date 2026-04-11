/**
 * 
 */
/**
 * 
 */
module big_project_test {
	
	requires javafx.controls;
	requires javafx.fxml;
	requires java.sql;
	
	opens fxmlui to javafx.fxml;
	opens fxmlui.table to javafx.fxml;
	opens teamproject to javafx.fxml;
	
	exports fxmlui;
	exports teamproject;
	exports UserInfo;
	
	opens UserInfo to javafx.fxml;
}