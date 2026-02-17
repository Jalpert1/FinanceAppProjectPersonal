package tableFunction;

import table.*;

public abstract class TableFunction {
	private final FunctionType functionType;
	private final FunctionParameters parameters;
	private final Domain domain;
	private final RowProperty row;
	public TableFunction(FunctionType functionType, FunctionParameters parameters, Domain domain, RowProperty row) {
		this.functionType = functionType;
		this.parameters = parameters;
		this.domain = domain;
		this.row = row;
	}
	public abstract Cell operate(Input input, ColumnProperty columnOut, RowProperty rowOut);
	public FunctionParameters getParameters() {
		return parameters;
	}
	public Domain getDomain() {
		return domain;
	}
	public RowProperty getRow() {
		return row;
	}
	public FunctionType getFunctionType() {
		return functionType;
	}
	public abstract TableFunctionColumn creatTableFunctionColumn();
}
