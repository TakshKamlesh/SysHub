package SnakesAndLadders.entities;

public class Snake extends Jump{

    public Snake(int startingPos, int endingPos) {
        this.startingPos = startingPos;
        this.endingPos = endingPos;
    }

    public int getStartingPos() {
        return startingPos;
    }

    public void setStartingPos(int startingPos) {
        this.startingPos = startingPos;
    }

    public int getEndingPos() {
        return endingPos;
    }

    public void setEndingPos(int endingPos) {
        this.endingPos = endingPos;
    }


}
