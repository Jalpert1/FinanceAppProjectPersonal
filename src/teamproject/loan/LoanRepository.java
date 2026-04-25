package teamproject.loan;

import teamproject.DatabaseConnection;
import teamproject.UserSession;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LoanRepository {

    public List<Loan> getAll() {
        List<Loan> loans = new ArrayList<>();
        String currentUuid = UserSession.getInstance().getCurrentUser().getUuid();
        String sql = "SELECT * FROM LoanFields WHERE UUID = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, currentUuid);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    loans.add(new Loan(
                        rs.getString("LoanID"),
                        rs.getString("UUID"),
                        rs.getDouble("Principal"),
                        rs.getDouble("Interest"),
                        rs.getInt("Term"),
                        rs.getDouble("AdditionalPayments"),
                        rs.getDate("StartDate").toLocalDate(),
                        rs.getString("LoanStatus"),
                        rs.getString("LoanType"),
                        rs.getString("LoanName")
                    ));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return loans;
    }

    public void save(Loan loan) {
        String currentUuid = UserSession.getInstance().getCurrentUser().getUuid();
        String sql;
        boolean isNew = loan.getLoanId() == null || loan.getLoanId().equals("NEW");

        if (isNew) {
            sql = "INSERT INTO LoanFields (LoanID, UUID, Principal, Interest, Term, AdditionalPayments, StartDate, LoanStatus, LoanType, LoanName) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        } else {
            sql = "UPDATE LoanFields SET UUID=?, Principal=?, Interest=?, Term=?, AdditionalPayments=?, StartDate=?, LoanStatus=?, LoanType=?, LoanName=? WHERE LoanID=? AND UUID=?";
        }

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            if (isNew) {
                String genId = "LN-" + java.util.UUID.randomUUID().toString().substring(0, 8).toUpperCase();
                pstmt.setString(1, genId);
                pstmt.setString(2, currentUuid);
                pstmt.setDouble(3, loan.getPrincipal());
                pstmt.setDouble(4, loan.getInterest());
                pstmt.setInt(5, loan.getTerm());
                pstmt.setDouble(6, loan.getAdditionalPayments());
                pstmt.setDate(7, java.sql.Date.valueOf(loan.getStartDate()));
                pstmt.setString(8, loan.getLoanStatus());
                pstmt.setString(9, loan.getLoanType());
                pstmt.setString(10, loan.getLoanName());
            } else {
                pstmt.setString(1, currentUuid);
                pstmt.setDouble(2, loan.getPrincipal());
                pstmt.setDouble(3, loan.getInterest());
                pstmt.setInt(4, loan.getTerm());
                pstmt.setDouble(5, loan.getAdditionalPayments());
                pstmt.setDate(6, java.sql.Date.valueOf(loan.getStartDate()));
                pstmt.setString(7, loan.getLoanStatus());
                pstmt.setString(8, loan.getLoanType());
                pstmt.setString(9, loan.getLoanName());
                pstmt.setString(10, loan.getLoanId());
                pstmt.setString(11, currentUuid);
            }
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void delete(String loanId) {
        String currentUuid = UserSession.getInstance().getCurrentUser().getUuid();
        String sql = "DELETE FROM LoanFields WHERE LoanID = ? AND UUID = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, loanId);
            pstmt.setString(2, currentUuid);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}