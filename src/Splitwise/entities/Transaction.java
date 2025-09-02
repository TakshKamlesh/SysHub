package Splitwise.entities;

import java.util.List;
import java.util.Map;

public class Transaction {

    private User payee;
    private Map<User, Integer> borrowers;
    private int amount;

    public Transaction(User payee, Map<User, Integer> borrowers, int amount) {
        System.out.println(payee.getName() + " spent " + amount);
        this.payee = payee;
        this.borrowers = borrowers;
        this.amount = amount;
    }

    public User getPayee() {
        return payee;
    }

    public void setPayee(User payee) {
        this.payee = payee;
    }

    public Map<User, Integer> getBorrowers() {
        return borrowers;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    public void setBorrowers(Map<User, Integer> borrowers) {
        this.borrowers = borrowers;
    }
}
