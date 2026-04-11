package teamproject;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserAuthReg {
	public boolean registerNewUser(User user) {

		String sql = "INSERT INTO `User Information` (`UUID`, `Username`, `Password`, `First Name`, `Last Name`, `E-mail`) VALUES (UUID(), ?, ?, ?, ?, ?)";

		try (Connection conn = DatabaseConnection.getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql)) {

			pstmt.setString(1, user.getEmail()); // Username
			pstmt.setString(2, user.getPassword()); // Password
			pstmt.setString(3, user.getFirstName()); // First Name
			pstmt.setString(4, user.getLastName()); // Last Name
			pstmt.setString(5, user.getEmail()); // E-mail (using email for both columns)

			return pstmt.executeUpdate() > 0;
		} catch (SQLException e) {
			System.err.println("Registration failed details:");
			e.printStackTrace();
			return false;
		}
	}

	public boolean authenticateUser(String email, String password) {

		String sql = "SELECT `First Name`, `Last Name`, `Username` FROM `User Information` WHERE `Username` = ? AND `Password` = ?";

		try (Connection conn = DatabaseConnection.getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql)) {

			pstmt.setString(1, email);
			pstmt.setString(2, password);

			try (ResultSet rs = pstmt.executeQuery()) {
				if (rs.next()) {

					User user = new User(rs.getString("First Name"), rs.getString("Last Name"),
							rs.getString("Username"));
					UserSession.getInstance().setCurrentUser(user);
					return true;
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
	}
}