package fxmlui.helper;

import java.sql.*;

public class DemoJDBC {
	public static void main(String[] args) throws SQLException, ClassNotFoundException {
		// Step 1: Load the JDBC driver
		Class.forName("com.mysql.cj.jdbc.Driver");
		System.out.println("Driver loaded");

		// Step 2: Establish a connection
		Connection connection = DriverManager.getConnection(
				"jdbc:mysql://149.255.39.15:3306/demo?user=demo&password=Jgsm8Nb3jffWMnhjIIB89Tik&useSSL=false");
		System.out.println("Database connected");

		// Step 3: Create a statement
		Statement statement = connection.createStatement();

		// Execute a statement
		// ResultSet rs = statement.executeQuery("SELECT * FROM customers LIMIT 10;");
		String sql = "SELECT contactName, contactTitle, address, city, postalCode, phone ";
		sql = sql + "FROM customers ";
		//sql = sql + "WHERE country = 'Mexico' ";
		ResultSet rs = statement.executeQuery(sql);

		// Step 4: Process ResultSet - Iterate through the result and print the
		// customers information
//		while (rs.next()) {
//			System.out.println(rs.getString(1) + "\t" + rs.getString(2) + "\t" + rs.getString(3));
//		}

		while (rs.next()) {
			System.out.println(rs.getString("contactName") + "\t" + rs.getString("contactTitle") + "\t"
					+ rs.getString("address") + "\t" + rs.getString("city") + "\t" + rs.getString("postalCode") + "\t"
					+ rs.getString("phone"));
		}

//		

//		while (rs.next()) {
//			System.out.println(rs.getString("customerID") + "\t" + rs.getString("companyName") + "\t"
//					+ rs.getString("contactName") + "\t" + rs.getString("contactTitle") + "\t"
//					+ rs.getString("address") + "\t" + rs.getString("city") + "\t" + rs.getString("region") + "\t"
//					+ rs.getString("postalCode") + "\t" + rs.getString("country") + "\t" + rs.getString("phone")
//					+ "\t" + rs.getString("fax"));
//			System.out.println("\n");
//
//		}

		// Close the connection
		connection.close();
	}
}