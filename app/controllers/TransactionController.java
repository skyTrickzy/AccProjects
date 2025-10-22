package src.app.controllers;

import src.app.enums.AccountType;
import src.app.interfaces.Observer;
import src.app.models.Account;
import src.app.models.Event;
import src.app.models.Transaction;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TransactionController implements Observer {

    /// identifier
    private Map<String, AccountType> accountTypeMap;

    private static List<Transaction> transactionList = new ArrayList<>();
    private static List<Transaction> debitGroup = new ArrayList<>();
    private static List<Transaction> creditGroup = new ArrayList<>();


    public TransactionController() {
            accountTypeMap = new HashMap<>();
            accountTypeMap.put("Cash [ASSET]", AccountType.ASSET);
            accountTypeMap.put("Inventory [ASSET]", AccountType.ASSET);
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

    public List<Transaction> filterByAccountType(AccountType type) {
        // returns a list depending on the account type

        return null;
    }

    public List<Transaction> filterByAccount(String acc) {
        // should return a list of specific account
        // this is useful if you want to get all the accounts and calculate
        return null;
    }

    public List<Transaction> sortedListByDate() {
        // optional
        return null;
    }

    public List<Transaction> getTransactionList() {
        return transactionList;
    }
}
    