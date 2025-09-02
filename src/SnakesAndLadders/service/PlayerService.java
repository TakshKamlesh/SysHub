package SnakesAndLadders.service;

import SnakesAndLadders.entities.Player;

import java.util.HashMap;
import java.util.Map;

public class PlayerService {

    private static Map<String, Player> playerList;

    public PlayerService(){
        playerList = new HashMap<>();
    }

    public Player getPlayer(String username){
        return playerList.get(username);
    }

    public void addPlayer(String username){
        playerList.put(username, new Player(username));
    }
}
