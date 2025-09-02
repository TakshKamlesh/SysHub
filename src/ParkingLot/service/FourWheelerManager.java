package ParkingLot.service;

import ParkingLot.entities.ParkingSpot;

import java.util.List;

public class FourWheelerManager extends ParkingSpotManager{
    public FourWheelerManager(List<ParkingSpot> listSpots) {
        super(listSpots);
    }
}
