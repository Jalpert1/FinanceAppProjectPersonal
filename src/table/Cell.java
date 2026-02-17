package table;

public class Cell {
	private ColumnProperty column;
	private RowProperty row;
	private Object data;
	public Cell(ColumnProperty column, RowProperty row, Object data) {
		this.column = column;
		this.row = row;
		this.data = data;
	}
	public Cell(ColumnProperty column, RowProperty row) {
		this(column, row, null);
	}
	public ColumnProperty getColumn() {
		return column;
	}
	public RowProperty getRow() {
		return row;
	}
	public Object getData() {
		return data;
	}
	@Override
	public boolean equals(Object o) {
		if(o instanceof Cell) {
			Cell cell = (Cell) o;
			return this.getColumn().equals(cell.getColumn()) && this.getRow().equals(cell.getRow());
		} else {
			return false;
		}
	}
	@Override
	public String toString() {
		return this.getData().toString();
	}
}
