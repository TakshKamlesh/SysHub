package SnakesAndLadders.service;

public class FirstThreeWins implements StoppingCondition{

    private final int LIMIT = 3;

    public boolean isOver(int playerWinCount) {
        return playerWinCount == LIMIT;
    }
}
