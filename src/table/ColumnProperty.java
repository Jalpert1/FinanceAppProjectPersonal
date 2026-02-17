package table;

public class ColumnProperty {
	private Object columnProperty;
	public ColumnProperty(Object columnProperty) {
		this.columnProperty = columnProperty;
	}
	public Object getColumnProperty() {
		return columnProperty;
	}
	@Override
	public boolean equals(Object o) {
		if(o instanceof ColumnProperty) {
			ColumnProperty column = (ColumnProperty) o;
			return this.getColumnProperty().equals(column.getColumnProperty());
		} else {
			return false;
		}
	}
	@Override
	public String toString() {
		return columnProperty.toString();
	}
}
