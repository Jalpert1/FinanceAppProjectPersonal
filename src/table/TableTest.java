package table;

public class TableTest {
	public static void main(String[] args) {
		ColumnProperty property1 = new ColumnProperty("Jan");
		ColumnProperty property2 = new ColumnProperty("Feb");
		ColumnProperty property3 = new ColumnProperty("March");
		ColumnProperty property4 = new ColumnProperty("April");
		RowProperty row1 = new RowProperty("Exp 1");
		RowProperty row2 = new RowProperty("Exp 2");
		RowProperty row3 = new RowProperty("Exp 3");
		RowProperty row4 = new RowProperty("Loan 1");
		Cell cell1 = new Cell(property3, row3, "$100");
		Cell cell2 = new Cell(property2, row2, "$200");
		Cell cell3 = new Cell(property1, row1, "$300");
		Cell cell4 = new Cell(property1, row4, "$50");
		Table table = new Table();
		table.addRow(row1);
		table.addRow(row2);
		table.addRow(row3);
		table.addRow(row4);
		table.addColumn(property1);
		table.addColumn(property2);
		table.addColumn(property3);
		table.addColumn(property4);
		table.addCell(cell1);
		table.addCell(cell2);
		table.addCell(cell3);
		table.addCell(cell4);
		/*DEMONSTRATION:
		 * 
		 * Cell cell5;
		 * TableFunction tableFunction = new TableFunction(parameters);
		 * cell5 = tableFunction(input);
		 * table.addCell(cell5);
		 *
		 */
		table.printTable();
		System.out.println(table.getCell(0,3));
		System.out.println(table.getCell(1,1));
	}
}
