package ParkingLot.service;

import ParkingLot.entities.Price;
import ParkingLot.entities.Ticket;
import ParkingLot.entities.Vehicle;
import ParkingLot.entities.VehicleType;

import java.util.Comparator;

public class DefaultPrice implements CostStrategy {

    private Price price;

    public int computeCost(Ticket ticket) {
        if(ticket.getVehicle().getType().equals(VehicleType.TWO_WHEELER))
            return price.twoWheelerPrice;
        else if(ticket.getVehicle().getType().equals(VehicleType.FOUR_WHEELER))
            return price.fourWheelerPrice;

        return -1;
    }
}
