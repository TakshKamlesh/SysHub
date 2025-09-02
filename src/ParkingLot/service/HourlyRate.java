package ParkingLot.service;

import ParkingLot.entities.Price;
import ParkingLot.entities.Ticket;
import ParkingLot.entities.VehicleType;

public class HourlyRate implements CostStrategy{

    private Price price;
    @Override
    public int computeCost(Ticket ticket) {
        long currentTime = System.currentTimeMillis();
        int vehiclePrice=0;
        if(ticket.getVehicle().getType().equals(VehicleType.TWO_WHEELER))
            vehiclePrice = price.twoWheelerPrice;
        else if(ticket.getVehicle().getType().equals(VehicleType.FOUR_WHEELER))
            vehiclePrice = price.fourWheelerPrice;

        return vehiclePrice*(int)(currentTime - ticket.getEntrytime());
    }
}
