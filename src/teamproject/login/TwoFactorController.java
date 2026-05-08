package teamproject.login;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class TwoFactorController {
    @FXML private TextField codeField;
    @FXML private Label errorLabel;

    @FXML
    private void handleVerify() {
        UserAuthReg auth = new UserAuthReg();
        if (auth.verify2FA(codeField.getText())) {
            switchScene("/teamproject/Landing/LandingPage.fxml");
        } else {
            errorLabel.setText("Invalid code");
            errorLabel.setVisible(true);
        }
    }

    private void switchScene(String fxmlPath) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource(fxmlPath));
            Stage stage = (Stage) codeField.getScene().getWindow();
            stage.getScene().setRoot(root);
            stage.centerOnScreen();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}