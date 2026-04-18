package teamproject.loan;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import teamproject.UserSession;
import java.io.IOException;
import java.util.Optional;

public class LoanEditorController {

    @FXML private Label lblHeader;
    @FXML private TextField txtLoanName;
    @FXML private TextField txtPrincipal;
    @FXML private TextField txtInterest;
    @FXML private TextField txtTerm;
    @FXML private TextField txtExtra; 
    @FXML private DatePicker dateStart;
    @FXML private ComboBox<String> comboStatus;
    @FXML private ComboBox<String> comboType;
    @FXML private Button btnDelete;

    private String currentLoanId = "NEW"; 
    private final LoanRepository repository = new LoanRepository();

    @FXML
    public void initialize() {
        if (comboStatus != null) {
            comboStatus.setItems(FXCollections.observableArrayList("Active", "Paid Off", "Delinquent"));
        }
        if (comboType != null) {
            comboType.setItems(FXCollections.observableArrayList("Fixed", "Variable", "Credit Card"));
        }
        updateDeleteButton();
    }

    public void setLoanData(Loan loan) {
        if (loan == null) return;
        this.currentLoanId = loan.getLoanId();
        if (lblHeader != null) lblHeader.setText("Edit Loan");
        txtLoanName.setText(loan.getLoanName());
        txtPrincipal.setText(String.valueOf(loan.getPrincipal()));
        txtInterest.setText(String.valueOf(loan.getInterest()));
        txtTerm.setText(String.valueOf(loan.getTerm()));
        txtExtra.setText(String.valueOf(loan.getAdditionalPayments()));
        dateStart.setValue(loan.getStartDate());
        comboStatus.setValue(loan.getLoanStatus());
        comboType.setValue(loan.getLoanType());
        updateDeleteButton();
    }

    private void updateDeleteButton() {
        if (btnDelete != null) {
            if (currentLoanId.equals("NEW")) {
                btnDelete.setVisible(false);
                btnDelete.setManaged(false);
                if (lblHeader != null) lblHeader.setText("Add New Loan");
            } else {
                btnDelete.setVisible(true);
                btnDelete.setManaged(true);
            }
        }
    }

    @FXML
    private void handleDelete(ActionEvent event) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Confirm Deletion");
        alert.setHeaderText("Delete Loan Entry");
        alert.setContentText("Are you sure you want to delete this record?");
        Optional<ButtonType> result = alert.showAndWait();
        if (result.isPresent() && result.get() == ButtonType.OK) {
            repository.delete(currentLoanId);
            goBack(event);
        }
    }

    @FXML
    private void handleSave(ActionEvent event) {
        String autoUuid = UserSession.getInstance().getCurrentUser().getUuid();
        try {
            Loan updatedLoan = new Loan(
                currentLoanId,
                autoUuid,
                Double.parseDouble(txtPrincipal.getText()),
                Double.parseDouble(txtInterest.getText()),
                Integer.parseInt(txtTerm.getText()),
                txtExtra.getText().isEmpty() ? 0 : Double.parseDouble(txtExtra.getText()),
                dateStart.getValue(),
                comboStatus.getValue(),
                comboType.getValue(),
                txtLoanName.getText()
            );
            repository.save(updatedLoan);
            goBack(event);
        } catch (Exception e) {
            e.printStackTrace();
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
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}