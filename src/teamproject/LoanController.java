package teamproject;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import java.io.IOException;

public class LoanController {

    @FXML private TableView<Loan> loanTable;
    @FXML private TableColumn<Loan, String> colLoanId;
    @FXML private TableColumn<Loan, String> colUuid;
    @FXML private TableColumn<Loan, Double> colPrincipal;
    @FXML private TableColumn<Loan, Double> colInterest;
    @FXML private TableColumn<Loan, String> colLoanType;
    @FXML private TableColumn<Loan, String> colLoanStatus;

    private final LoanRepository repository = new LoanRepository();

    @FXML
    public void initialize() {
        if (colLoanId != null) colLoanId.setCellValueFactory(new PropertyValueFactory<>("loanId"));
        if (colUuid != null) colUuid.setCellValueFactory(new PropertyValueFactory<>("uuid"));
        if (colPrincipal != null) colPrincipal.setCellValueFactory(new PropertyValueFactory<>("principal"));
        if (colInterest != null) colInterest.setCellValueFactory(new PropertyValueFactory<>("interest"));
        if (colLoanType != null) colLoanType.setCellValueFactory(new PropertyValueFactory<>("loanType"));
        if (colLoanStatus != null) colLoanStatus.setCellValueFactory(new PropertyValueFactory<>("loanStatus"));
        
        refreshData();
    }

    private void refreshData() {
        if (loanTable != null) {
            loanTable.getItems().setAll(repository.getAll());
        }
    }

    @FXML
    private void handleManageLoan(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("LoanEditor.fxml"));
            Parent root = loader.load();
            
            Loan selectedLoan = loanTable.getSelectionModel().getSelectedItem();
            if (selectedLoan != null) {
                LoanEditorController editor = loader.getController();
                editor.setLoanData(selectedLoan);
            }

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void handleBack(ActionEvent event) {
        try {
            // Matches LandingPage.fxml exactly as shown in your files
            Parent root = FXMLLoader.load(getClass().getResource("LandingPage.fxml"));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}