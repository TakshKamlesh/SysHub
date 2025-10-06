package Elevator.entities;

import java.util.Collections;
import java.util.PriorityQueue;

public class Elevator {

    private int id;
    private int currentFloor;
    private Status status;
    private PriorityQueue<Integer> upQueue;
    private PriorityQueue<Integer> downQueue;

    public Elevator(int id) {
        this.id = id;
        this.currentFloor = 0;
        this.status = Status.IDLE;
        this.upQueue = new PriorityQueue<>(Collections.reverseOrder());
        this.downQueue = new PriorityQueue<>();
    }

    public PriorityQueue<Integer> getUpQueue() {
        return upQueue;
    }

    public PriorityQueue<Integer> getDownQueue() {
        return downQueue;
    }

    public int getId() {
        return id;
    }

    public int getCurrentFloor() {
        return currentFloor;
    }

    public void setCurrentFloor(int currentFloor) {
        this.currentFloor = currentFloor;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }
}
