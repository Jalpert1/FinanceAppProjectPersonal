package teamproject.UserInfo;


import java.sql.*;
import java.util.*;

import teamproject.DatabaseConnection;

public class UserProfileRepository {

	
	
	
	public UserInfo findbyUUID(UUID targetUuid) {
		//space in table!
		String sql = "SELECT * FROM `User Information` WHERE UUID = ?";
		UserInfo user = null;
		
		try (Connection dbconn = DatabaseConnection.getConnection();
			PreparedStatement pstmt = dbconn.prepareStatement(sql)) {
			
			
			pstmt.setString(1, targetUuid.toString());
			
			try (ResultSet rs = pstmt.executeQuery()) {
				
				//only for one user
				if (rs.next()) {
					
					user = new UserInfo(
						UUID.fromString(rs.getString("UUID")),
						rs.getString("Username"),
						rs.getString("Password"),
						rs.getString("First Name"),
						rs.getString("Last Name"),
						rs.getString("E-mail"));
				}
			}
			
		} catch (SQLException e) {
			System.err.println("Database error while fetching user: " + targetUuid);
			e.printStackTrace();
			return null;
		}
		return user;
		
	}
	public boolean updateUser(UserInfo updatedUser) {
		
		String sql = "UPDATE `User Information` SET Username = ?, Password = ?, `First Name` = ?, "
				+ "`Last Name` = ?, `E-mail` = ? WHERE UUID = ?";
		
		try (Connection dbconn = DatabaseConnection.getConnection();
				PreparedStatement pstmt = dbconn.prepareStatement(sql)) {
			
			//must define UserInfo getters
			pstmt.setString(1, updatedUser.getUsername());
			pstmt.setString(2, updatedUser.getPassword());
			pstmt.setString(3, updatedUser.getFirstName());
			pstmt.setString(4, updatedUser.getLastName());
			pstmt.setString(5, updatedUser.getEmail());
			
			//WHERE clause
			
			pstmt.setString(6, updatedUser.getUuid().toString());
			
			//rows affected
			int rowsAffected = pstmt.executeUpdate();
			
			//should be greater than one if successful
			return rowsAffected > 0;
			
		} catch (SQLException e) {
			
			System.err.println("Failed to update user: " + updatedUser.getUsername());
			e.printStackTrace();
			return false;
		}
	}
	
	public boolean deleteUserbyUUID(UUID targetUuid) throws SQLException {
		String sqldel = "DELETE FROM `User Information` WHERE UUID = ?";
		
		try (Connection dbconn = DatabaseConnection.getConnection();
			PreparedStatement pstmt = dbconn.prepareStatement(sqldel))	 {
			
			pstmt.setString(1,  targetUuid.toString());
			
			int rowsAffected = pstmt.executeUpdate();
			
			return rowsAffected == 1;
		}
				
		
	}
	
	
	
	
}
