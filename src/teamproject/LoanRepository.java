package teamproject;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class LoanRepository {

    public List<Loan> getAll() {
        List<Loan> loans = new ArrayList<>();
        String sql = "SELECT * FROM LoanFields"; // Table name from your screenshot

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                // IMPORTANT: Strings inside rs.get... must match phpMyAdmin columns exactly
                loans.add(new Loan(
                    rs.getString("LoanID"),            
                    rs.getString("UUID"),              
                    rs.getDouble("Principal"),         
                    rs.getDouble("Interest"),          
                    rs.getInt("Term"),                 
                    rs.getDouble("AdditionalPayments"),
                    rs.getDate("StartDate").toLocalDate(), 
                    rs.getString("LoanStatus"),        
                    rs.getString("LoanType")           
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return loans;
    }

    public void save(Loan loan) {
        String sql;
        boolean isNew = loan.getLoanId().equals("NEW");

        if (isNew) {
            // Columns updated to match PascalCase structure
            sql = "INSERT INTO LoanFields (LoanID, UUID, Principal, Interest, Term, " +
                  "AdditionalPayments, StartDate, LoanStatus, LoanType) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        } else {
            sql = "UPDATE LoanFields SET UUID=?, Principal=?, Interest=?, Term=?, " +
                  "AdditionalPayments=?, StartDate=?, LoanStatus=?, LoanType=? WHERE LoanID=?";
        }

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            if (isNew) {
                String genId = "LN-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
                pstmt.setString(1, genId);
                pstmt.setString(2, loan.getUuid());
                pstmt.setDouble(3, loan.getPrincipal());
                pstmt.setDouble(4, loan.getInterest());
                pstmt.setInt(5, loan.getTerm());
                pstmt.setDouble(6, loan.getAdditionalPayments());
                pstmt.setDate(7, java.sql.Date.valueOf(loan.getStartDate()));
                pstmt.setString(8, loan.getLoanStatus());
                pstmt.setString(9, loan.getLoanType());
            } else {
                pstmt.setString(1, loan.getUuid());
                pstmt.setDouble(2, loan.getPrincipal());
                pstmt.setDouble(3, loan.getInterest());
                pstmt.setInt(4, loan.getTerm());
                pstmt.setDouble(5, loan.getAdditionalPayments());
                pstmt.setDate(6, java.sql.Date.valueOf(loan.getStartDate()));
                pstmt.setString(7, loan.getLoanStatus());
                pstmt.setString(8, loan.getLoanType());
                pstmt.setString(9, loan.getLoanId());
            }
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void delete(String loanId) {
        String sql = "DELETE FROM LoanFields WHERE LoanID = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, loanId);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}