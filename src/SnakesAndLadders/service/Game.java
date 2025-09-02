package SnakesAndLadders.service;

import SnakesAndLadders.entities.*;

import java.util.*;

public class Game {

    private Board board;
    private List<Player> players;
    private List<Snake> snakes;
    private List<Ladder> ladders;
    private int boardSize;
    private StoppingCondition stoppingCondition;
    private Queue<Player> playerQueue;
    private Map<Player, Boolean> hasWon;
    private Dice dice;

    public Game(List<Player> players, List<Snake> snakes, List<Ladder> ladders,
                int boardSize, StoppingCondition stoppingCondition, int diceCount){

        this.players = players;
        this.ladders = ladders;
        this.snakes = snakes;
        this.boardSize = boardSize;
        this.stoppingCondition = stoppingCondition;
        this.playerQueue = new LinkedList<>();
        this.hasWon = new HashMap<>();
        this.dice = new Dice(diceCount);
    }

    public void createGame(){

        setupBoard();
        for(Player player : players){
            player.setCurrPos(0);
            playerQueue.add(player);
            hasWon.put(player, false);
        }
        start();
    }

    private void setupBoard(){

        board = new Board();
        board.setLadders(ladders);
        board.setSnakes(snakes);

        List<Integer> boardArray = new ArrayList<>(Collections.nCopies(boardSize+1, -1));
        for(Ladder ladder : ladders){
            boardArray.set(ladder.getStartingPos(), ladder.getEndingPos());
        }
        for(Snake snake : snakes){
            boardArray.set(snake.getStartingPos(), snake.getEndingPos());
        }
        board.setBoard(boardArray);
    }

    private void start(){

        int playerWonCount = 0;
        while(!playerQueue.isEmpty() && stoppingCondition.isOver(playerWonCount)){

            Player curr = playerQueue.poll();
            System.out.println(curr.getPlayerName() + " is rolling the dice ");
            int rollValue = rollDice();
            System.out.println("roll value is "  +rollValue);
            int currPosition = curr.getCurrPos();
            int travelLimit = Math.min(boardSize, currPosition + rollValue);
            int traversedDistance = 0;
            for(int finalPosition = currPosition;finalPosition<=travelLimit;finalPosition++){
                if(board.getBoard().get(finalPosition)!=-1){
                    if(board.getBoard().get(finalPosition) > finalPosition)
                        System.out.println("ladder encountered");
                    else
                        System.out.println("snake encountered");
                    finalPosition = board.getBoard().get(finalPosition);
                    travelLimit = Math.min(boardSize, finalPosition + rollValue - traversedDistance);
                }
                traversedDistance++;
            }
            curr.setCurrPos(travelLimit);
            if(travelLimit == boardSize){
                System.out.println(curr.getPlayerName() + " has completed the game, position : " + playerWonCount + 1);
                playerWonCount++;
            }
            else{
                playerQueue.add(curr);
            }
        }
    }

    private int rollDice(){

        int min = 1;
        int max = 6*dice.getNumberOfDie();

        Random random = new Random();
        return random.nextInt(max) + min;
    }
}
