package Splitwise.service;

import Splitwise.entities.User;
import Splitwise.entities.UserPaymentGraph;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SplitwiseService {

    private UserPaymentGraph userPaymentGraph;

    public SplitwiseService(){
        userPaymentGraph = new UserPaymentGraph();
//        System.out.println("upg : " + userPaymentGraph.getUPM().size());
    }

    public void report(User user){
        System.out.println("");
        System.out.println("processing new request");
        Map<User, Float> transactions = userPaymentGraph.getUPM().get(user);
        for(User borrower : transactions.keySet()){
            float sentAmount = transactions.get(borrower);
            float borrowedAmount = 0;
            if(userPaymentGraph.getUPM().get(borrower).get(user) == null){
                System.out.println("user " + user.getName() + " does not owe " + borrower.getName());
            }
            else{
                borrowedAmount = userPaymentGraph.getUPM().get(borrower).get(user);
            }

            if(sentAmount > borrowedAmount){
                System.out.println(user.getName() + " is owed " + (sentAmount - borrowedAmount) + " by " + borrower.getName());
            }
            else if(sentAmount == borrowedAmount){
                System.out.println(user.getName() + " and " + borrower.getName() + " are settled up ");
            }
            else{
                System.out.println(user.getName() + " owes " + (borrowedAmount - sentAmount) + " to " + borrower.getName());
            }
        }
    }
}
