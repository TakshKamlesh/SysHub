package SplitwiseApp.entities;

import java.util.List;

public class Expense {

    private User payee;
    private String title;
    private int amount;
    private boolean splitEqually;
    private Group group;
    private List<Integer> splits;

    public User getPayee() {
        return payee;
    }

    public void setPayee(User payee) {
        this.payee = payee;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    public boolean isSplitEqually() {
        return splitEqually;
    }

    public void setSplitEqually(boolean splitEqually) {
        this.splitEqually = splitEqually;
    }

    public Group getGroup() {
        return group;
    }

    public void setGroup(Group group) {
        this.group = group;
    }

    public List<Integer> getSplits() {
        return splits;
    }

    public void setSplits(List<Integer> splits) {
        this.splits = splits;
    }
}
