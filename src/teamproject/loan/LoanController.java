package teamproject.loan;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.List;

public class LoanController {

    @FXML private TableView<Loan> loanTable;
    @FXML private TableColumn<Loan, String> colLoanId;
    @FXML private TableColumn<Loan, String> colUuid;
    @FXML private TableColumn<Loan, Double> colPrincipal;
    @FXML private TableColumn<Loan, Double> colInterest;
    @FXML private TableColumn<Loan, String> colLoanType;
    @FXML private TableColumn<Loan, String> colLoanStatus;

    @FXML private Label lblTotalMonthly;
    @FXML private Label lblTotalPrincipal;
    @FXML private Label lblTotalInterest;

    private final LoanRepository repository = new LoanRepository();

    @FXML
    public void initialize() {
        colLoanId.setCellValueFactory(new PropertyValueFactory<>("loanId"));
        colUuid.setCellValueFactory(new PropertyValueFactory<>("uuid"));
        colPrincipal.setCellValueFactory(new PropertyValueFactory<>("principal"));
        colInterest.setCellValueFactory(new PropertyValueFactory<>("interest"));
        colLoanType.setCellValueFactory(new PropertyValueFactory<>("loanType"));
        colLoanStatus.setCellValueFactory(new PropertyValueFactory<>("loanStatus"));
        refreshData();
    }

    private void refreshData() {
        List<Loan> loans = repository.getAll();
        loanTable.getItems().setAll(loans);
        updateStatistics(loans);
    }

    private void updateStatistics(List<Loan> loans) {
        double monthly = 0;
        double principal = 0;
        double interest = 0;
        for (Loan loan : loans) {
            monthly += loan.getTotalMonthlyOutflow();
            principal += loan.getPrincipal();
            interest += loan.getTotalInterestCost();
        }
        if (lblTotalMonthly != null) lblTotalMonthly.setText(String.format("$%.2f", monthly));
        if (lblTotalPrincipal != null) lblTotalPrincipal.setText(String.format("$%.2f", principal));
        if (lblTotalInterest != null) lblTotalInterest.setText(String.format("$%.2f", interest));
    }

    @FXML
    private void handleManageLoan(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/teamproject/loan/LoanEditor.fxml"));
            Parent root = loader.load();
            Loan selected = loanTable.getSelectionModel().getSelectedItem();
            if (selected != null) {
                LoanEditorController editor = loader.getController();
                editor.setLoanData(selected);
            }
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