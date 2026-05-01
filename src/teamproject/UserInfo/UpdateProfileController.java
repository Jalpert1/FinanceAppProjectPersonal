package teamproject.UserInfo;
import javafx.fxml.*;


import java.util.*;

import javafx.scene.*;
import javafx.stage.*;
import javafx.scene.control.*;
import javafx.event.ActionEvent;


public class UpdateProfileController {

	
	private UserProfileRepository repository = new UserProfileRepository();
	@FXML
	private Label LabUUID;
	
	@FXML
	private TextField txUsername;
	
	@FXML 
	private PasswordField txPassword;
	
	@FXML
	private TextField txFirstName;
	
	@FXML
	private TextField txLastName;
	
	@FXML
	private TextField txEmail;
	
	@FXML
	private Button btSaveChanges;
	
	@FXML
	private Button btCancel;
	
	@FXML
	private Button btReturn;
	
	private UserInfo Editeduser;
	
	
	
	public void initData(UserInfo user) {
		
		this.Editeduser = user;
		
		LabUUID.setText(user.getUuid().toString());
		txUsername.setText(user.getUsername());
		txPassword.setText(user.getPassword());
		txFirstName.setText(user.getFirstName());
		txLastName.setText(user.getLastName());
		txEmail.setText(user.getEmail());
		
		
	}
	
	@FXML
	public void handleCancel(ActionEvent event) {
		initData(this.Editeduser);
		System.out.println("Changes reset...");
	}
	@FXML
	public void handleSaveChanges(ActionEvent event) {
		
		//overriding the old data with that of the textfields
		this.Editeduser.setUsername(txUsername.getText());
		this.Editeduser.setPassword(txPassword.getText());
		this.Editeduser.setFirstName(txFirstName.getText());
		this.Editeduser.setLastName(txLastName.getText());
		this.Editeduser.setEmail(txEmail.getText());
		
		boolean database_success = repository.updateUser(this.Editeduser);
		
		//could add error messages if needed
	}
	@FXML
	public void handleReturn(ActionEvent event) {
		try {
			
			FXMLLoader loader = new FXMLLoader(getClass().getResource("UserProfile.fxml"));
			Parent root = loader.load();
			
			
			Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
			stage.setScene(new Scene(root));
			stage.setTitle("User Profile Dashboard");
			stage.show();
			
		} catch (Exception ev) {
			System.err.println("Failed to return to main User Info dashboard");
			ev.printStackTrace();
		}
	}
	
}
