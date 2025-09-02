package Splitwise.service;

import Splitwise.entities.User;
import Splitwise.entities.UserPaymentGraph;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class UserService {

    private static int id;
    private UserPaymentGraph userPaymentGraph;
    private Map<String,User> users;

    public UserService(){
        id = 0;
        userPaymentGraph = new UserPaymentGraph();
        users = new HashMap<>();
    }

    public void addUser(String name){

        User user = new User(name, id);
        userPaymentGraph.addUser(user);
//        System.out.println("graph size : " + userPaymentGraph.getUPM().size() + " id : " + id);
        users.put(name, user);
        id++;
    }

    public UserPaymentGraph getUPG(){
        return userPaymentGraph;
    }

    public Map<String, User> getUserMap(){
        return users;
    }
}
