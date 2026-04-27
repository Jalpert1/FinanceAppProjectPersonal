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
import javafx.stage.Stage;
import teamproject.loan.Loan;
import teamproject.loan.LoanRepository;

import java.io.IOException;
import java.util.List;


public class LLMController {
	@FXML private SplitPane dataSourcePane;
	@FXML private TextArea loanTextArea;
	@FXML private TextArea budgetTextArea;
	
	private final LoanRepository repository = new LoanRepository();
	
	@FXML
	private void initialize() {
		dataSourcePane.setVisible(false);
//should probably handle in try-catch: if error fetching data, then this sets defaults
		refreshData();
	}
	
	private void refreshData() {
		refreshLoanData();
	}
	
	private void refreshLoanData() {
		List<Loan> loans = repository.getAll();
		loanTextArea.setText(loans.toString());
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
		String question = "Generic Question";
		sendPrompt(question, event);
	}
	
	private void assemblePrompt(String question) {
		System.out.println(question);
	}
	
	private void sendPrompt(String question, ActionEvent event) {
		assemblePrompt(question);
		try {
            Parent root = FXMLLoader.load(getClass().getResource("/teamproject/llmPage/LLMAnswerPage.fxml"));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
        } catch (IOException e) {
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
