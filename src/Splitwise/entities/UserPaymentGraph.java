package Splitwise.entities;

import java.util.*;

public class UserPaymentGraph {

    private static Map<User, Map<User, Float>> userPaymentMatrix;

    public UserPaymentGraph(){
        if(userPaymentMatrix == null)
        userPaymentMatrix = new HashMap<>();
    }

    public void addUser(User user){
        userPaymentMatrix.put(user, new HashMap<>());
//        System.out.println("graph size : " + userPaymentMatrix.size());
    }

    public void updateUPM(User user, User borrower, float amount){
//        System.out.println("user : " + user.toString());
        if(userPaymentMatrix.get(user).get(borrower) == null){
            userPaymentMatrix.get(user).put(borrower, amount);
        }
        else{
            userPaymentMatrix.get(user).put(borrower, userPaymentMatrix.get(user).get(borrower) + amount);
        }

    }

    public Map<User, Map<User, Float>> getUPM(){
        return userPaymentMatrix;
    }
}
