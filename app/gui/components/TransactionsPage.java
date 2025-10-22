package src.app.gui.components;

import src.app.controllers.TransactionController;
import src.app.enums.AccountType;
import src.app.models.Account;
import src.app.models.Transaction;

import javax.swing.*;
import javax.swing.table.AbstractTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;

public class TransactionsPage extends JPanel {

    private TransactionController controller = new TransactionController();
    private TransactionTable table = null;


    public TransactionsPage() {
        controller.getListBasedOnState();

        controller.onUpdate(() -> {
            controller.getListBasedOnState();
            table.setList(controller.getControlledList());
            table.repaint();
            table.revalidate();
        });

        table = new TransactionTable(controller.getControlledList());
        setOpaque(false);
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane);
    }
}

class TransactionTable extends JTable {

    private TransactionTableModel tableModel;

    public TransactionTable(List<Transaction> transactionList) {
        tableModel = new TransactionTableModel(transactionList);
        this.setModel(tableModel);
        setRowHeight(50);
        tableHeader.setFont(new Font("Arial", Font.BOLD, 20));
        setFont(new Font("Arial", Font.PLAIN, 16));
    }

    public TransactionTableModel getTableModel() {
        return tableModel;
    }

    public void setList(List<Transaction> l) {
        tableModel.setTransactionList(l);
    }

    private static class TransactionTableModel extends AbstractTableModel {
        private  List<Transaction> transactionList;
        private final String[] columnNames = {"Date", "Description", "Debit", "Credit", "Amount"};

        public TransactionTableModel(List<Transaction> transactionList) {
            this.transactionList = transactionList;
        }

        public void setTransactionList(List<Transaction> transactionList) {
            this.transactionList = transactionList;
        }

        @Override
        public int getRowCount() {
            return transactionList.size();
        }

        @Override
        public int getColumnCount() {
            return columnNames.length;
        }

        @Override
        public String getColumnName(int column) {
            return columnNames[column];
        }

        @Override
        public Object getValueAt(int rowIndex, int columnIndex) {
            Transaction transaction = transactionList.get(rowIndex);
            switch (columnIndex) {
                case 0:
                    return transaction.getDate();
                case 1:
                    return transaction.getDescription();
                case 2:
                   String debit = transaction.getDebitAccount().getAccount();
                   return debit.replaceAll("\\s*\\[.*\\]", "");
                case 3:
                    String credit = transaction.getCreditAccount().getAccount();
                    return credit.replaceAll("\\s*\\[.*\\]", "");
                case 4:
                    return transaction.getAmount();

                    default:
                    return null;
            }
        }

        @Override
        public boolean isCellEditable(int rowIndex, int columnIndex) {
            return false;
        }

    }
}
