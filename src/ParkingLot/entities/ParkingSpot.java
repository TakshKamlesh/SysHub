package ParkingLot.entities;

import StrategyDesignPattern.Vehicle;

public class ParkingSpot {

    private int id;
    private boolean isEmpty;
    private Vehicle vehicle;

    public void parkVehicle(Vehicle vehicle){
        this.vehicle = vehicle;
        isEmpty = false;
    }

    public void removeVehicle(){
        if(isEmpty){
            System.out.println("parking spot already empty");
            return;
        }

        this.vehicle = null;
        isEmpty = true;
    }
}
