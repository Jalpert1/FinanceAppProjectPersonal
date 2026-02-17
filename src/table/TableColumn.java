package table;

import java.util.ArrayList;

public class TableColumn {
	private ColumnProperty columnProperty;
	private ArrayList<Cell> cells;
	public TableColumn(ColumnProperty columnProperty) {
		this.columnProperty = columnProperty;
		cells = new ArrayList<Cell>();
	}
	public ColumnProperty getColumnProperty() {
		return columnProperty;
	}
	public int addCell(Cell cell) {
		if(this.getColumnProperty().equals(cell.getColumn())) {
			if(!cells.contains(cell)) {
				cells.add(cell);
				return 1;
			} else {
				cells.remove(cell);
				cells.add(cell);
				return 2;
			}
		} else {
			return 0;
		}
	}
	public Cell getCell(RowProperty row) {
		Cell target = new Cell(this.getColumnProperty(), row);
		for(Cell cell : cells) {
			if(cell.equals(target)) {
				return cell;
			}
		}
		return null;
	}
	//INCOMPLETE METHOD
	public Cell getCell(int row) {
		return null;
	}
	//INCOMPLETE METHOD
	public int getCellRowIndex() {
		return 0;
	}
	//INCOMPLETE METHOD
	public void printColumn() {
		for(Cell cell : cells) {
			System.out.print("\t" + cell);
		}
		System.out.println();
	}
	public void printColumn(RowProperty[] rowList) {
		for(RowProperty row : rowList) {
			Cell target = new Cell(this.getColumnProperty(), row);
			if(cells.contains(target)) {
				Cell cell = this.getCell(row);
				System.out.print("\t" + cell);
			} else {
				System.out.print("\t" + " ");
			}
		}
	}
	@Override
	public boolean equals(Object o) {
		if(o instanceof TableColumn) {
			TableColumn column = (TableColumn) o;
			return this.getColumnProperty().equals(column.getColumnProperty());
		} else {
			return false;
		}
	}
}
