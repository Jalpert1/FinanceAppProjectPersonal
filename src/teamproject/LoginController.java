package teamproject;

import java.io.IOException;
import java.net.URL; // Added missing import

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class LoginController {
	@FXML
	private TextField usernameField;
	@FXML
	private PasswordField passwordField;
	@FXML
	private Label errorLabel;

	@FXML
	private void handleLogin() {
		errorLabel.setVisible(false);
		String user = usernameField.getText();
		String pass = passwordField.getText();

		UserAuthReg auth = new UserAuthReg();
		if (auth.authenticateUser(user, pass)) {
			System.out.println("Logged in!");
			// switchScene("dashboard.fxml");
		} else {
			errorLabel.setText("Invalid credentials");
			errorLabel.setVisible(true);
			errorLabel.setManaged(true);
		}
	}

	/**
	 * This is the method your FXML is looking for! It must match the
	 * onAction="#goToRegister" in your login.fxml
	 */
	@FXML
	private void goToRegister() {
		switchScene("registration.fxml");
	}

	private void switchScene(String fxmlName) {
		try {
			// Updated path to match your 'fxml' folder in resources
			URL resource = getClass().getResource("/fxml/" + fxmlName);

			if (resource == null) {
				System.err.println("CRITICAL: Resource not found at /fxml/" + fxmlName);
				return;
			}

			Parent root = FXMLLoader.load(resource);
			Stage stage = (Stage) usernameField.getScene().getWindow();

			// Set the new root to the existing scene for a smoother transition
			stage.getScene().setRoot(root);
			stage.sizeToScene(); // Optional: adjust window size to new content
			stage.centerOnScreen();

		} catch (IOException e) {
			System.err.println("Error switching to " + fxmlName);
			e.printStackTrace();
		}
	}
}