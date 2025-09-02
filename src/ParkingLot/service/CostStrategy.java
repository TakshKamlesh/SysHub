package ParkingLot.service;

import ParkingLot.entities.Price;
import ParkingLot.entities.Ticket;

public interface CostStrategy {

    public int computeCost(Ticket ticket);
}
