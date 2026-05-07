package teamproject.Landing;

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
	    switchScene(event, "/teamproject/loan/Dashboard.fxml", "Loan Portfolio Dashboard");
	}

    @FXML private void goToBudget(ActionEvent event) { 
    	switchScene(event, "/teamproject/Budget/BudgetPage.fxml", "Budgeting Module");
    }
    
    @FXML
    private void goToUserInfo(ActionEvent event) {
        switchScene(event, "/teamproject/UserInfo/UserProfile.fxml", "User Information");
    }
    @FXML private void goToAIAnalyzer(ActionEvent event) { 
    	switchScene(event, "/teamproject/llmPage/LLMPage.fxml", "AI Financial Advisor");
    }

    private void switchScene(ActionEvent event, String fxmlFilePath, String title) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlFilePath));
            
            if (loader.getLocation() == null) {
                throw new IOException("Could not find FXML file at: " + fxmlFilePath);
            }

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(loader.load()));
            stage.setTitle(title);
            stage.show();
        } catch (IOException e) { 
            e.printStackTrace(); 
        }
    }
}