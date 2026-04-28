package teamproject.llmPage;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.SplitPane;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleButton;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import teamproject.loan.Loan;
import teamproject.loan.LoanRepository;

import java.io.IOException;
import java.util.List;

import com.fasterxml.jackson.core.JsonProcessingException;


public class LLMController {
	@FXML private Text errorMessage;
	@FXML private SplitPane dataSourcePane;
	@FXML private TextArea loanTextArea;
	@FXML private TextArea budgetTextArea;
	private LoanRepository repository;
	
	@FXML
	private void initialize() {
		dataSourcePane.setVisible(false);
		errorMessage.setVisible(false);
		errorMessage.setText("This text is not intended to be seen.");
		repository = new LoanRepository();
//should probably handle in try-catch: if error fetching data, then this sets defaults
		refreshData();
	}
	
	private void refreshData() {
		refreshLoanData();
	}
	
	private void refreshLoanData() {
		try {
			loanTextArea.setText(getLoanDataJSON());
		} catch (JsonProcessingException e) {
			loanTextArea.setText("ERROR LOADING LOAN DATA");
			errorMessage.setVisible(true);
			errorMessage.setText("ERROR: could not load loan data");
		}
	}
	
	private void refreshBudgetData() {
		budgetTextArea.setText("[Budget Data]");
	}
	
	@FXML
	private void toggleDataView(ActionEvent event) {
		ToggleButton dataSourceViewButton = (ToggleButton) event.getSource();
		boolean selected = dataSourceViewButton.isSelected();
		dataSourcePane.setVisible(selected);
		if(selected) {
			dataSourceViewButton.setText("Hide Data Sources");
		} else {
			dataSourceViewButton.setText("View Data Sources");
		}
	}
	
	@FXML
	private void handleQuery(ActionEvent event) {
		System.out.println("Handling Query");
		String question = ((TextField) event.getSource()).getText();
		sendPrompt(question, event);
	}
	
	@FXML
	private void handleGenericQuery(ActionEvent event) {
		System.out.println("Handling Generic Query");
		String question = "I would like general financial advice";
		sendPrompt(question, event);
	}
	
	private String getDataJSON() throws JsonProcessingException {
		String dataJSON;
		String loanDataJSON = getLoanDataJSON();
		dataJSON = loanDataJSON;
		return dataJSON;
	}
	
	private String getLoanDataJSON() throws JsonProcessingException {
		return new JSONConverter(repository).getJSON();
	}
	
	private void sendPrompt(String question, ActionEvent event) {
		try {
			errorMessage.setText("Loading...please do not spam requests");
			errorMessage.setVisible(true);
			String data = getDataJSON();
			LLMSession.getInstance().setPromptManager(question, data);
            Parent root = FXMLLoader.load(getClass().getResource("/teamproject/llmPage/LLMAnswerPage.fxml"));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
        } catch(JsonProcessingException e) {
        	errorMessage.setText("ERROR: could not load loan data");
        	errorMessage.setVisible(true);
        	e.printStackTrace();
        } catch (IOException e) {
        	errorMessage.setText("ERROR: issue connecting to Gemini");
            errorMessage.setVisible(true);
        	e.printStackTrace();
        }
	}
	
	@FXML
	private void handleBack(ActionEvent event) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/teamproject/Landing/LandingPage.fxml"));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
