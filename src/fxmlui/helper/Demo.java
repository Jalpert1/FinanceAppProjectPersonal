package fxmlui.helper;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

//import projfxmldemo.AppUtil;

public class Demo {

	public static void main(String[] args) {
//		Uncomment each of the method below to test for its usage
//		demoSHA();
		demoAES();
//		demoSql();
//		demoUserSql();
		
		//System.out.println("Validate login status: " +AppUtil.isLoginValid("htruong2@ccc.edu", "htruong2@ccc.edu"));
		//System.out.println("Validate login status: " +AppUtil.isLoginValid("htruong2@ccc.edu", "LovedCis@244"));
		
	}

	static void demoSHA() {
		System.out.println("This is my password: " + Utils.getSHA("LovedCis@244"));
		System.out.println(Utils.getSHA("my secret1"));
		System.out.println("  my hashed password: " + Utils.getSHA("password123"));
		System.out.println("my original password: " + Utils.getSHA("password123"));
	}

	static void demoAES() {
		String msg = "Hello CIS244 students\nPlease complete the following tasks and fill in your logics to complete the project";

		System.out.println(" Original message: " + msg);

		String encryptedMsg = Utils.encrypt(msg);
		System.out.println("Encrypted message: " + encryptedMsg);

		String decryptedMsg = Utils.decrypt(encryptedMsg);
		System.out.println("Decrypted message: " + decryptedMsg);

	}

	static void demoUserSql() {

		try {
			String password = Utils.getSHA("htruong2@ccc.edu");

			String sql = "SELECT * FROM users WHERE password = ? ";

			DbHelper dal = new DbHelper();

			Connection conn = dal.getConnection();

			PreparedStatement pStmt = conn.prepareStatement(sql);
//
//			// Set Parameters
			pStmt.setString(1, password);
			
			ResultSet rs = pStmt.executeQuery();
			
			if(rs.next()) {
				System.out.println("Found record");
				System.out.println("email: " + rs.getString("email"));
				System.out.println("password: " + rs.getString("password"));
			}
			else {
				System.out.println("Not found record");
			}

		} catch (Exception ex) {
			System.out.println("Error: " + ex.getMessage());
		}

	}

	static void demoSql() {
		System.out.println(DbHelper.getDbtype());
//		demoExecuteQuery("SELECT * FROM customers LIMIT 5");

		System.out.println("Before deleting");
		demoExecuteQuery("SELECT *" + "\n" +
						 "FROM customers " + "\n" +
						 "WHERE country = 'Mexico' " + "\n" +
						 "ORDER BY address desc" );
		
		demoPreparedStatementExecuteQuery("ANATR"); 
		
		System.out.println("After deleted");
		demoExecuteQuery("SELECT *" + "\n" +
				 "FROM customers " + "\n" +
				 "WHERE country = 'Mexico' " + "\n" +
				 "ORDER BY address desc" );

	}

	static void demoExecuteQuery(String sql) {

		DbHelper dal = new DbHelper();

		Connection conn = dal.getConnection();

		ResultSet rs = dal.executeQuery(conn, sql);

		ArrayList<String> al = dal.getColumnNames(rs);
		for (String name : al) {
			System.out.println("field name: " + name);
		}

		try {
			while (rs.next()) {
				System.out.println(rs.getString("customerID") + "\t" + rs.getString("companyName") + "\t"
						+ rs.getString("contactName") + "\t" + rs.getString("contactTitle") + "\t"
						+ rs.getString("address") + "\t" + rs.getString("city") + "\t" + rs.getString("region") + "\t"
						+ rs.getString("postalCode") + "\t" + rs.getString("country") + "\t" + rs.getString("phone")
						+ "\t" + rs.getString("fax"));
				System.out.println("\n");

			}
		} catch (SQLException e) {

			e.printStackTrace();
		}

		dal.closeConnection(conn);
	}

	static void demoPreparedStatementExecuteQuery(String customerId) {

		DbHelper dal = new DbHelper();

		Connection conn = dal.getConnection();

		try {

			String sql = "Delete From customers where customerId = ?";

			PreparedStatement pStmt = conn.prepareStatement(sql);

			// Set Parameters
			pStmt.setString(1, customerId);

			pStmt.execute();

		} catch (SQLException e) {

			e.printStackTrace();
		}

		dal.closeConnection(conn);

	}
}

