package src.app.gui.components;

import javax.swing.*;
import javax.swing.table.AbstractTableModel;
import java.awt.*;
import java.util.ArrayList;

public class TransactionsPage extends JPanel {

    public TransactionsPage() {
        setOpaque(false);
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        ArrayList<String> columns = new ArrayList<>();
        columns.add("Name");
        columns.add("Age");

        ArrayList<ArrayList<Object>> rows = new ArrayList<>();
        ArrayList<Object> row1 = new ArrayList<>();
        row1.add("Alice");
        row1.add(25);
        ArrayList<Object> row2 = new ArrayList<>();
        row2.add("Bob");
        row2.add(30);

        rows.add(row1);
        rows.add(row2);

        Table table = new Table(rows, columns);
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane);
    }
}

// idk
class Table extends JTable {

    private MyTableModel tableModel;

    public Table(ArrayList<ArrayList<Object>> data, ArrayList<String> columnNames) {
        tableModel = new MyTableModel(data, columnNames);
        this.setModel(tableModel);
    }

    // Custom TableModel class
    private class MyTableModel extends AbstractTableModel {
        private final ArrayList<ArrayList<Object>> data;
        private final ArrayList<String> columnNames;

        // Constructor
        public MyTableModel(ArrayList<ArrayList<Object>> data, ArrayList<String> columnNames) {
            this.data = data;
            this.columnNames = columnNames;
        }

        @Override
        public int getRowCount() {
            return data.size();
        }

        @Override
        public int getColumnCount() {
            return columnNames.size();
        }

        @Override
        public String getColumnName(int column) {
            return columnNames.get(column);
        }

        @Override
        public Object getValueAt(int rowIndex, int columnIndex) {
            return data.get(rowIndex).get(columnIndex);
        }

        @Override
        public void setValueAt(Object aValue, int rowIndex, int columnIndex) {
        }

        @Override
        public boolean isCellEditable(int rowIndex, int columnIndex) {
            return false;
        }
    }
}
