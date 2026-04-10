package fxmlui.table;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TablePosition;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import fxmlui.helper.DbHelper;

public class CustomerController {

	@FXML
	private TableView<Customer> customerTable;

	@FXML
	private TableColumn<Customer, String> colCustomerID;

	@FXML
	private TableColumn<Customer, String> colCompanyName;

	@FXML
	private TableColumn<Customer, String> colContactName;

	@FXML
	private TableColumn<Customer, String> colContactTitle;

	@FXML
	private TableColumn<Customer, String> colAddress;

	@FXML
	private TableColumn<Customer, String> colCity;

	@FXML
	private TableColumn<Customer, String> colRegion;

	@FXML
	private TableColumn<Customer, String> colPostalCode;

	@FXML
	private TableColumn<Customer, String> colCountry;

	@FXML
	private TableColumn<Customer, String> colPhone;

	@FXML
	private TableColumn<Customer, String> colFax;

	private final ObservableList<Customer> customerData = FXCollections.observableArrayList();

	@FXML
	public void initialize() {
		configureColumns();
		loadCustomers();

		customerTable.getSelectionModel().setCellSelectionEnabled(true);
	}

	private void configureColumns() {
		colCustomerID.setCellValueFactory(new PropertyValueFactory<>("customerID"));
		colCompanyName.setCellValueFactory(new PropertyValueFactory<>("companyName"));
		colContactName.setCellValueFactory(new PropertyValueFactory<>("contactName"));
		colContactTitle.setCellValueFactory(new PropertyValueFactory<>("contactTitle"));
		colAddress.setCellValueFactory(new PropertyValueFactory<>("address"));
		colCity.setCellValueFactory(new PropertyValueFactory<>("city"));
		colRegion.setCellValueFactory(new PropertyValueFactory<>("region"));
		colPostalCode.setCellValueFactory(new PropertyValueFactory<>("postalCode"));
		colCountry.setCellValueFactory(new PropertyValueFactory<>("country"));
		colPhone.setCellValueFactory(new PropertyValueFactory<>("phone"));
		colFax.setCellValueFactory(new PropertyValueFactory<>("fax"));
	}

	private ArrayList<Customer> getCustomers(String sql) {

		ArrayList<Customer> customers = new ArrayList<>();

		DbHelper dal = new DbHelper();

		Connection conn = dal.getConnection();

		ResultSet rs = dal.executeQuery(conn, sql);

		try {
			while (rs.next()) {
				customers.add(new Customer(rs.getString("customerID"), rs.getString("companyName"),
						rs.getString("contactName"), rs.getString("contactTitle"), rs.getString("address"),
						rs.getString("city"), rs.getString("region"), rs.getString("postalCode"),
						rs.getString("country"), rs.getString("phone"), rs.getString("fax")));

			}
		} catch (SQLException e) {

			e.printStackTrace();
		}

		dal.closeConnection(conn);

		return customers;
	}

	private void loadCustomers() {
		try {
			String sql = "SELECT *" + "\n" + "FROM customers";

			List<Customer> customers = getCustomers(sql);

			customerData.setAll(customers);
			customerTable.setItems(customerData);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@FXML
	void onMouseClicked(MouseEvent event) {

		if (event.getClickCount() == 2) {
			if (event.getClickCount() == 2 && !customerTable.getSelectionModel().getSelectedCells().isEmpty()) {
				TablePosition<Customer, ?> position = customerTable.getSelectionModel().getSelectedCells().get(0);

				int row = position.getRow();
				TableColumn<Customer, ?> column = position.getTableColumn();

				Customer selectedCustomer = customerTable.getItems().get(row);
				Object cellValue = column.getCellData(selectedCustomer);

				System.out.println("Row: " + row);
				System.out.println("Column: " + column.getText());
				System.out.println("Cell value: " + cellValue);
			}
		}
	}

}
