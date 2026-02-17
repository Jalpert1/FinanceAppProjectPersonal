package tableFunction;

import table.*;

public abstract class TableFunctionColumn extends SpecializedColumn {
	public TableFunctionColumn(ColumnProperty columnProperty) {
		super(columnProperty);
	}
	//may be good to throw an Exception in case where necessary properties/rows have not been set
	public abstract TableFunction createTableFunction();
}
