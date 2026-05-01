package teamproject.UserInfo;
import javafx.fxml.*;

import java.util.*;
import javafx.scene.*;
import javafx.stage.*;
import javafx.scene.control.*;
import javafx.event.ActionEvent;


public class DeleteProfileController {
	
	@FXML
	private Button btReturnUserProfile;
	
	@FXML
	private Label labWarn;
	
	@FXML
	private PasswordField passwordSign;
	
	@FXML
	private Button btDeleteAccount;
	
	private UserInfo currUser; 
	private UserProfileRepository UserRepo;
	
	@FXML
	public void handleReturnUserProfile(ActionEvent event) {
		try {
			FXMLLoader loader = new FXMLLoader(getClass().getResource("UserProfile.fxml"));
			Parent root = loader.load();
			
			Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
			stage.setScene(new Scene(root));
			stage.setTitle("User Profile Dashboard");
			stage.show();
		} catch (Exception ev) {
			System.err.println("Failed to return to main UserInfo Dashboard!");
			ev.printStackTrace();
		}
	}
	
	public void initialize() {
		UserRepo = new UserProfileRepository();
	}
	
	public void initData(UserInfo user) {
		this.currUser = user;
		labWarn.setText(user.getFirstName() + ", please enter your password to confirm account deletion. If you dont want to delete your account, click on the return to User Profile Page Button! ");
	}
	
	@FXML
	public void handleDeleteAccount(ActionEvent event) {
		String passwordResponse = passwordSign.getText();
		
		if (!passwordResponse.equals(currUser.getPassword())) {
			labWarn.setText("Incorrect Password. Please try again.");
			passwordSign.clear();
			return;
		}
		
		boolean isDeleted = false;
		try {
			isDeleted = UserRepo.deleteUserbyUUID(currUser.getUuid());
		} catch (Exception e) {
			System.err.println("Database error during deletion of user: " + currUser.getUuid());
			e.printStackTrace();
		}
		
		if (isDeleted) {
			 try {
		            FXMLLoader loader = new FXMLLoader(getClass().getResource("/teamproject/login/login.fxml"));
		            Parent editRoot = loader.load();
		            
		            
		            Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
		            stage.setScene(new Scene(editRoot));
		            stage.setTitle("Edit User Profile");
		            stage.show();
		        } catch (Exception ev) {
		            System.err.println("Failed to load Edit screen.");
		            ev.printStackTrace();
		        }
    } else {
			labWarn.setText("An unexpected database error occured. Please try again later.");
		}
	}
	
	
}
