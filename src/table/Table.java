package table;

import java.util.ArrayList;
import java.util.List;

public class Table {
	ArrayList<TableColumn> columns;
	ArrayList<RowProperty> rows;
	public Table() {
		columns = new ArrayList<TableColumn>();
		rows = new ArrayList<RowProperty>();
	}
	public boolean addColumn(ColumnProperty column) {
		TableColumn tableColumn = new TableColumn(column);
		if(!columns.contains(tableColumn)) {
			columns.add(tableColumn);
			return true;
		} else {
			return false;
		}
	}
	public boolean addRow(RowProperty row) {
		if(!rows.contains(row)) {
			rows.add(row);
			return true;
		} else {
			return false;
		}
	}
	public Cell getCell(ColumnProperty targetColumn, RowProperty targetRow) {
		TableColumn column = this.locateColumn(targetColumn);
		if(column != null) {
			return column.getCell(targetRow);
		} else {
			return null;
		}
	}
	public Cell getCell(int x, int y) {
		ColumnProperty column = columns.get(x).getColumnProperty();
		RowProperty row = rows.get(y);
		return getCell(column, row);
	}
	public int addCell(Cell cell) {
		TableColumn column = this.locateColumn(cell.getColumn());
		if(column != null) {
			return column.addCell(cell);
		} else {
			return 0;
		}
	}
	//method below works but may not be recommended, so commented out
	/*
	public int addCell(ColumnProperty targetColumn, RowProperty targetRow, Object data) {
		Cell cell = new Cell(targetColumn, targetRow, data);
		return addCell(cell);
	}
	*/
	public TableColumn locateColumn(ColumnProperty targetColumn) {
		boolean columnFound = false;
		TableColumn column = null;
		for(TableColumn tableColumn : columns) {
			if(tableColumn.getColumnProperty().equals(targetColumn)) {
				column = tableColumn;
				columnFound = true;
				break;
			}
		}
		if(columnFound) {
			return column;
		} else {
			return null;
		}
	}
	public void printTable() {
		String rowLabels = "";
		RowProperty[] rowArrangement = rows.toArray(RowProperty[]::new);
		for(RowProperty row : rows) {
			rowLabels += "\t" + row;
		}
		System.out.println(rowLabels);
		for(TableColumn column : columns) {
			System.out.print(column.getColumnProperty());
			column.printColumn(rowArrangement);
			System.out.println();
		}
	}
}
