package teamproject.llmPage;

import java.io.IOException;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TextArea;
import javafx.stage.Stage;

public class LLMAnswerPageController {
	@FXML private TextArea llmResponseArea;
	
	@FXML
	private void handleBack(ActionEvent event) {
		try {
            Parent root = FXMLLoader.load(getClass().getResource("/teamproject/llmPage/LLMPage.fxml"));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
        } catch (IOException e) {
            e.printStackTrace();
        }
	}
	@FXML
	private void handleDashboardRequest(ActionEvent event) {
		try {
            Parent root = FXMLLoader.load(getClass().getResource("/teamproject/Landing/LandingPage.fxml"));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
        } catch (IOException e) {
            e.printStackTrace();
        }
	}
	@FXML
	private void handleReply() {
		System.out.println("Reply test");
	}
	@FXML
	private void handleGenericReply() {
		System.out.println("Generic reply test");
	}
}
