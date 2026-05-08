package teamproject.login;

import java.io.IOException;
import java.net.URL;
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
            if (user.equals("admin@demo.com")) {
                switchScene("/teamproject/Landing/LandingPage.fxml");
            } else {
                switchScene("/teamproject/login/TwoFactor.fxml");
            }
        } else {
            errorLabel.setText("Invalid credentials");
            errorLabel.setVisible(true);
            errorLabel.setManaged(true);
        }
    }

    @FXML
    private void goToRegister() {
        switchScene("/teamproject/login/Registration.fxml");
    }

    private void switchScene(String fxmlPath) {
        try {
            URL resource = getClass().getResource(fxmlPath);
            if (resource == null) return;
            Parent root = FXMLLoader.load(resource);
            Stage stage = (Stage) usernameField.getScene().getWindow();
            stage.getScene().setRoot(root);
            stage.sizeToScene();
            stage.centerOnScreen();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}