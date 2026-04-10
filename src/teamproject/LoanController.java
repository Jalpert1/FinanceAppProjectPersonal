package teamproject;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.collections.FXCollections;
import java.util.*;

public class LoanController {

    @FXML private TableView<Loan> loanTable;
    @FXML private TableColumn<Loan, String> colLoanId, colUuid;
    @FXML private TableColumn<Loan, Double> colPrincipal, colInterest, colMonthlyPmt;
    @FXML private TableColumn<Loan, String> colLoanType;
    @FXML private Label lblTotalMonthly, lblTotalPrincipal, lblTotalInterest;

    private final LoanRepository repo = new LoanRepository();

    @FXML
    public void initialize() {
        colLoanId.setCellValueFactory(new PropertyValueFactory<>("loanId"));
        colUuid.setCellValueFactory(new PropertyValueFactory<>("uuid"));
        colPrincipal.setCellValueFactory(new PropertyValueFactory<>("principal"));
        colInterest.setCellValueFactory(new PropertyValueFactory<>("interest"));
        colMonthlyPmt.setCellValueFactory(new PropertyValueFactory<>("monthlyPayment"));
        colLoanType.setCellValueFactory(new PropertyValueFactory<>("loanType"));
        
        refreshData();
    }

    private void refreshData() {
        List<Loan> data = repo.getAll();
        loanTable.setItems(FXCollections.observableArrayList(data));
        
        double totalP = 0, totalM = 0, totalI = 0;
        for (Loan l : data) {
            totalP += l.getPrincipal();
            totalM += l.getTotalMonthlyOutflow();
            totalI += l.getTotalInterestCost();
        }
        
        lblTotalPrincipal.setText(String.format("$%.2f", totalP));
        lblTotalMonthly.setText(String.format("$%.2f", totalM));
        lblTotalInterest.setText(String.format("$%.2f", totalI));
    }

    @FXML
    private void handleManageLoan() {
        Loan selected = loanTable.getSelectionModel().getSelectedItem();
        List<String> choices = Arrays.asList("Add New Loan", "Edit Selected", "Delete Selected");
        
        ChoiceDialog<String> dialog = new ChoiceDialog<>("Add New Loan", choices);
        dialog.setTitle("Loan Management");
        dialog.setHeaderText("Action Menu");
        dialog.setContentText("Select an action:");

        dialog.showAndWait().ifPresent(choice -> {
            switch (choice) {
                case "Add New Loan" -> openEditor(null);
                case "Edit Selected" -> {
                    if (selected != null) openEditor(selected);
                    else showWarning("Please select a loan to edit.");
                }
                case "Delete Selected" -> {
                    if (selected != null) confirmDelete(selected);
                    else showWarning("Please select a loan to delete.");
                }
            }
        });
    }

    private void openEditor(Loan loan) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("LoanEditor.fxml"));
            Stage stage = new Stage();
            stage.setScene(new Scene(loader.load()));
            stage.initModality(Modality.APPLICATION_MODAL);
            
            LoanEditorController controller = loader.getController();
            controller.setLoan(loan);
            
            stage.showAndWait();
            refreshData(); 
        } catch (Exception e) { e.printStackTrace(); }
    }

    private void confirmDelete(Loan loan) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION, 
            "Delete Loan " + loan.getLoanId() + "?", ButtonType.YES, ButtonType.NO);
        alert.showAndWait().ifPresent(response -> {
            if (response == ButtonType.YES) {
                repo.delete(loan.getLoanId());
                refreshData();
            }
        });
    }

    private void showWarning(String msg) {
        new Alert(Alert.AlertType.WARNING, msg).show();
    }
}