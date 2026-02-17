package table;

public class RowProperty {
	private Object rowProperty;
	public RowProperty(Object rowProperty) {
		this.rowProperty = rowProperty;
	}
	public Object getRowProperty() {
		return rowProperty;
	}
	@Override
	public boolean equals(Object o) {
		if(o instanceof RowProperty) {
			RowProperty row = (RowProperty) o;
			return this.getRowProperty().equals(row.getRowProperty());
		} else {
			return false;
		}
	}
	@Override
	public String toString() {
		return rowProperty.toString();
	}
}
