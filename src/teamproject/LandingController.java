package teamproject;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.Node;
import javafx.event.ActionEvent;
import java.io.IOException;

public class LandingController {

    @FXML
    private void goToLoanCalculator(ActionEvent event) {
        switchScene(event, "Dashboard.fxml", "Loan Portfolio Dashboard");
    }

    @FXML private void goToBudget(ActionEvent event) { System.out.println("Budgeting Module..."); }
    @FXML private void goToUserInfo(ActionEvent event) { System.out.println("User Info Module..."); }
    @FXML private void goToAIAnalyzer(ActionEvent event) { System.out.println("AI Analyzer Module..."); }

    private void switchScene(ActionEvent event, String fxmlFile, String title) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlFile));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(loader.load()));
            stage.setTitle(title);
            stage.show();
        } catch (IOException e) { e.printStackTrace(); }
    }
}