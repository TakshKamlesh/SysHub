package Splitwise;

import Splitwise.entities.Transaction;
import Splitwise.entities.User;
import Splitwise.service.SplitwiseService;
import Splitwise.service.TransactionService;
import Splitwise.service.UserService;

import java.util.HashMap;
import java.util.Map;

public class SplitwiseMain {

    public static void main(String args[]){
        UserService userService = new UserService();
        TransactionService transactionService = new TransactionService();
        userService.addUser("a");
        userService.addUser("b");
        userService.addUser("c");
        userService.addUser("d");
        userService.addUser("e");
        Map<User, Integer> t1 = new HashMap<>();
        t1.put(userService.getUserMap().get("b"), 40);
        t1.put(userService.getUserMap().get("d"), 35);
        t1.put(userService.getUserMap().get("e"), 15);
        Transaction transaction = new Transaction(userService.getUserMap().get("a"), t1, 4000);
        transactionService.addTransaction(transaction);
        SplitwiseService splitwiseService = new SplitwiseService();
        splitwiseService.report(userService.getUserMap().get("a"));
        Map<User, Integer> t2 = new HashMap<>();
        t2.put(userService.getUserMap().get("a"), 10);
        t2.put(userService.getUserMap().get("d"), 50);
        t2.put(userService.getUserMap().get("c"), 25);
        Transaction transaction2 = new Transaction(userService.getUserMap().get("b"), t2, 5000);
        transactionService.addTransaction(transaction2);
        splitwiseService.report(userService.getUserMap().get("b"));
        splitwiseService.report(userService.getUserMap().get("d"));
    }
}
