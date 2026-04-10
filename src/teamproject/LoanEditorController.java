package teamproject;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;
import java.time.LocalDate;

public class LoanEditorController {

    @FXML private TextField txtUuid, txtPrincipal, txtInterest, txtTerm, txtExtra;
    @FXML private DatePicker dateStart;
    @FXML private ComboBox<String> comboStatus, comboType;
    @FXML private Label lblHeader;
    
    private Loan currentLoan;
    private final LoanRepository repo = new LoanRepository();

    @FXML
    public void initialize() {
        comboStatus.getItems().addAll("Active", "Inactive", "Prospective");
        comboType.getItems().addAll("Fixed", "Variable", "CreditCard");
        
        // Percent mask listener
        txtInterest.focusedProperty().addListener((obs, old, focused) -> {
            if (!focused) {
                if (!txtInterest.getText().isEmpty()) 
                    txtInterest.setText(String.format("%.2f%%", parse(txtInterest.getText())));
            } else {
                txtInterest.setText(txtInterest.getText().replace("%", ""));
            }
        });
    }

    public void setLoan(Loan loan) {
        this.currentLoan = loan;
        if (loan != null) {
            lblHeader.setText("Editing Loan: " + loan.getLoanId());
            txtUuid.setText(loan.getUuid());
            txtPrincipal.setText(String.valueOf(loan.getPrincipal()));
            txtInterest.setText(String.format("%.2f%%", loan.getInterest()));
            txtTerm.setText(String.valueOf(loan.getTerm()));
            txtExtra.setText(String.valueOf(loan.getAdditionalPayments()));
            dateStart.setValue(loan.getStartDate());
            comboStatus.setValue(loan.getLoanStatus());
            comboType.setValue(loan.getLoanType());
        } else {
            lblHeader.setText("New Loan Entry");
            dateStart.setValue(LocalDate.now());
        }
    }

    @FXML
    private void handleSave() {
        try {
            Loan loan = new Loan(
                currentLoan == null ? "NEW" : currentLoan.getLoanId(),
                txtUuid.getText().trim(),
                parse(txtPrincipal.getText()),
                parse(txtInterest.getText()),
                (int) parse(txtTerm.getText()),
                parse(txtExtra.getText()),
                dateStart.getValue(),
                comboStatus.getValue(),
                comboType.getValue()
            );
            repo.save(loan);
            ((Stage) txtUuid.getScene().getWindow()).close();
        } catch (Exception e) {
            new Alert(Alert.AlertType.ERROR, "Invalid input. Check numeric fields.").show();
        }
    }

    private double parse(String val) {
        if (val == null || val.isBlank()) return 0;
        return Double.parseDouble(val.replaceAll("[^\\d.]", ""));
    }

    @FXML private void handleCancel() { ((Stage) txtUuid.getScene().getWindow()).close(); }
}