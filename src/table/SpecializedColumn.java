package table;

public abstract class SpecializedColumn extends TableColumn {
	public SpecializedColumn(ColumnProperty columnProperty) {
		super(columnProperty);
		if(!validColumnProperty(columnProperty)) {
			throw new IllegalArgumentException("Invalid Column Property");
		}
	}
	@Override
	public int addCell(Cell cell) {
		if(!validRow(cell.getRow())) {
			throw new IllegalArgumentException("Invalid Row Property");
		}
		return super.addCell(cell);
	}
	public abstract boolean validColumnProperty(ColumnProperty columnProperty);
	public abstract boolean validRow(RowProperty row);
}
