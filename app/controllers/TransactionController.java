package src.app.controllers;

import src.app.enums.AccountType;
import src.app.enums.ListType;
import src.app.interfaces.Observer;
import src.app.interfaces.Repaint;
import src.app.models.Account;
import src.app.models.Event;
import src.app.models.Executors;
import src.app.models.Transaction;

import javax.swing.table.AbstractTableModel;
import java.time.LocalDate;
import java.util.*;

public class TransactionController implements Observer {

    private Executors executors = new Executors();
    /// identifier
    private Map<String, AccountType> accountTypeMap;

    private static List<Transaction> transactionList = new ArrayList<>();

    private List<Transaction> controlledList;

    private ListType type = ListType.SORTED;

    public TransactionController() {
            getTransactionList();

            accountTypeMap = new HashMap<>();
            accountTypeMap.put("Cash [Asset]", AccountType.ASSET);
            accountTypeMap.put("Inventory [Asset]", AccountType.ASSET);
    }

    @Override
    public void Update(Event<?> e) {
    }

    public void addTransaction(LocalDate date,
                               String description,
                               String debit,
                               String credit,
                               int amount) {

        Account debitAccount = null;
        Account creditAccount = null;


        if (accountTypeMap.containsKey(debit)) {
            System.out.println(debit);
            AccountType debitType = accountTypeMap.get(debit);
            debitAccount = new Account(debit, debitType);
        }

        if (accountTypeMap.containsKey(credit)) {
            AccountType creditType = accountTypeMap.get(credit);
            creditAccount = new Account(credit, creditType);
        }

        Transaction transaction = new Transaction(date, description, debitAccount, creditAccount, amount);
        transactionList.add(transaction);
    }

    public List<Transaction> getControlledList() {
        return controlledList;
    }

    public void getListBasedOnState() {
        switch (type) {
            case ListType.SORTED -> {
                List<Transaction> tmp = DeepCopy(transactionList);
                tmp.sort(Comparator.comparing(Transaction::getDate).reversed());
                controlledList = tmp;
            }
        }
   }

   public List<Transaction> DeepCopy(List<Transaction> transactionList) {
       List<Transaction> copiedList = new ArrayList<>();
       for (Transaction t : transactionList) {
           copiedList.add(new Transaction(t.getID(), t.getDate(), t.getDescription(), t.getDebitAccount(), t.getCreditAccount(), (int) t.getAmount()));
       }
       return copiedList;
   }

    public List<Transaction> getTransactionList() {
        return transactionList;
    }

    public void onUpdate(Repaint repaint) {
        executors.add(repaint);
    }
}
    