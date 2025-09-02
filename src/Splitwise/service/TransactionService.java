package Splitwise.service;

import Splitwise.entities.Transaction;
import Splitwise.entities.User;
import Splitwise.entities.UserPaymentGraph;

public class TransactionService {

    public void addTransaction(Transaction transaction){

        UserService userService = new UserService();
        UserPaymentGraph userPaymentGraph = userService.getUPG();
//        System.out.println("upg : " + userPaymentGraph.getUPM().size());
        int paidAmount = transaction.getAmount();
        for(User borrower : transaction.getBorrowers().keySet()){
            int contribution = transaction.getBorrowers().get(borrower);
            float owedAmount = ((float)contribution/100)*paidAmount;
            userPaymentGraph.updateUPM(transaction.getPayee(),borrower, owedAmount);
        }
    }
}
