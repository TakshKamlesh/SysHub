package Elevator.entities;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Building {

    private int numberOfFloors;
    private int numberOfElevators;
    private List<Elevator> elevators;

    public int getNumberOfFloors() {
        return numberOfFloors;
    }

    public int getNumberOfElevators() {
        return numberOfElevators;
    }

    public List<Elevator> getElevators() {
        return elevators;
    }

    public Building(int numberOfFloors, int numberOfElevators) {
        this.numberOfFloors = numberOfFloors;
        this.numberOfElevators = numberOfElevators;
        this.elevators = new ArrayList<>();
        for(int i = 0; i < numberOfElevators; i++) {
            this.elevators.add(new Elevator(i + 1));
        }
    }


}
