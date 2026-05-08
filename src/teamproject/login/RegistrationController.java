package teamproject.login;

import java.net.URL;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import teamproject.User;

public class RegistrationController {
    @FXML
    private TextField firstNameField, lastNameField, emailField;
    @FXML
    private PasswordField passwordField, confirmPasswordField;

    @FXML
    private void handleRegister() {
        String fName = firstNameField.getText();
        String lName = lastNameField.getText();
        String email = emailField.getText();
        String pass = passwordField.getText();

        if (fName.isEmpty() || email.isEmpty() || pass.isEmpty()) {
            showAlert("Error", "Please fill in all fields.");
            return;
        }
        if (!pass.equals(confirmPasswordField.getText())) {
            showAlert("Error", "Passwords do not match.");
            return;
        }

        User newUser = new User(fName, lName, email, pass);
        UserAuthReg auth = new UserAuthReg();

        if (auth.registerNewUser(newUser)) {
            showAlert("Success", "Account created!");
            goToLogin();
        } else {
            showAlert("Error", "Registration failed. Email might be taken.");
        }
    }

    @FXML
    private void goToLogin() {
        try {
            URL resource = getClass().getResource("/teamproject/login/Login.fxml");
            if (resource == null) return;
            Parent root = FXMLLoader.load(resource);
            Stage stage = (Stage) emailField.getScene().getWindow();
            stage.getScene().setRoot(root);
            stage.centerOnScreen();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void showAlert(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
}