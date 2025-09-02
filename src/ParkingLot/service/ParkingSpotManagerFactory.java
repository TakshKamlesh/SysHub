package ParkingLot.service;

import ParkingLot.entities.ParkingSpot;
import ParkingLot.entities.VehicleType;

import java.util.List;

public class ParkingSpotManagerFactory {

    public ParkingSpotManager getParkingSpotManager(VehicleType vehicleType, List<ParkingSpot> spots){

        if(vehicleType.equals(VehicleType.FOUR_WHEELER))
            return new FourWheelerManager(spots);
        else if(vehicleType.equals(VehicleType.TWO_WHEELER))
            return new TwoWheelerManager(spots);

        return null;
    }
}
