package teamproject.login;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.util.Duration;

public class TwoFactorController {
    @FXML private TextField codeField;
    @FXML private Label timerLabel;
    @FXML private Label errorLabel;
    @FXML private Button resendButton;
    
    private int secondsRemaining = 60;
    private Timeline timeline;

    @FXML
    public void initialize() {
        startTimer();
    }

    private void startTimer() {
        secondsRemaining = 60;
        resendButton.setDisable(true);
        if (timeline != null) timeline.stop();
        
        timeline = new Timeline(new KeyFrame(Duration.seconds(1), e -> {
            secondsRemaining--;
            timerLabel.setText("Code expires in: " + secondsRemaining + "s");
            if (secondsRemaining <= 0) {
                timeline.stop();
                resendButton.setDisable(false);
                timerLabel.setText("Code expired. Please resend.");
            }
        }));
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();
    }

    @FXML
    private void handleVerify() {
        UserAuthReg auth = new UserAuthReg();
        String input = codeField.getText();
        
        // Checks against magic code or generated code
        if (auth.verify2FA(input)) {
            if (timeline != null) timeline.stop();
            switchScene("/teamproject/Landing/LandingPage.fxml");
        } else {
            errorLabel.setText("Invalid or expired code");
            errorLabel.setVisible(true);
        }
    }

    @FXML
    private void handleResend() {
        // Trigger your Jakarta Mail resend logic here
        errorLabel.setVisible(false);
        startTimer();
    }

    private void switchScene(String fxmlPath) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource(fxmlPath));
            Stage stage = (Stage) codeField.getScene().getWindow();
            stage.getScene().setRoot(root);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}