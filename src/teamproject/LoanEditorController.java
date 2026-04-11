package teamproject;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import java.io.IOException;
import java.time.LocalDate;

public class LoanEditorController {

    @FXML private TextField txtUUID;
    @FXML private TextField txtPrincipal;
    @FXML private TextField txtInterest;
    @FXML private TextField txtTerm;
    @FXML private TextField txtAdditionalPayments;
    @FXML private DatePicker dpStartDate;
    @FXML private ComboBox<String> cbLoanStatus;
    @FXML private ComboBox<String> cbLoanType;

    private String currentLoanId = "NEW"; 
    private final LoanRepository repository = new LoanRepository();

    public void setLoanData(Loan loan) {
        if (loan == null) return;
        this.currentLoanId = loan.getLoanId();
        
        if (txtUUID != null) txtUUID.setText(loan.getUuid());
        if (txtPrincipal != null) txtPrincipal.setText(String.valueOf(loan.getPrincipal()));
        if (txtInterest != null) txtInterest.setText(String.valueOf(loan.getInterest()));
        if (txtTerm != null) txtTerm.setText(String.valueOf(loan.getTerm()));
        if (txtAdditionalPayments != null) txtAdditionalPayments.setText(String.valueOf(loan.getAdditionalPayments()));
        if (dpStartDate != null) dpStartDate.setValue(loan.getStartDate());
        if (cbLoanStatus != null) cbLoanStatus.setValue(loan.getLoanStatus());
        if (cbLoanType != null) cbLoanType.setValue(loan.getLoanType());
    }

    @FXML
    private void handleSave(ActionEvent event) {
        try {
            double principal = parseDoubleSafe(txtPrincipal);
            double interest = parseDoubleSafe(txtInterest);
            int term = parseIntSafe(txtTerm);
            double addPayments = parseDoubleSafe(txtAdditionalPayments);
            LocalDate start = (dpStartDate != null && dpStartDate.getValue() != null) ? dpStartDate.getValue() : LocalDate.now();
            
            String uuid = (txtUUID != null) ? txtUUID.getText() : "";
            String status = (cbLoanStatus != null) ? cbLoanStatus.getValue() : "Active";
            String type = (cbLoanType != null) ? cbLoanType.getValue() : "Fixed";

            Loan updatedLoan = new Loan(currentLoanId, uuid, principal, interest, term, addPayments, start, status, type);
            repository.save(updatedLoan);
            
            goBack(event);
        } catch (Exception e) {
            goBack(event); 
        }
    }

    @FXML
    private void handleCancel(ActionEvent event) {
        goBack(event);
    }

    private void goBack(ActionEvent event) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("Dashboard.fxml"));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private double parseDoubleSafe(TextField field) {
        try {
            return (field != null && !field.getText().isEmpty()) ? Double.parseDouble(field.getText()) : 0.0;
        } catch (NumberFormatException e) { return 0.0; }
    }

    private int parseIntSafe(TextField field) {
        try {
            return (field != null && !field.getText().isEmpty()) ? Integer.parseInt(field.getText()) : 0;
        } catch (NumberFormatException e) { return 0; }
    }
}