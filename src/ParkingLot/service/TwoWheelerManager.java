package ParkingLot.service;

import ParkingLot.entities.ParkingSpot;

import java.util.List;

public class TwoWheelerManager extends ParkingSpotManager{
    public TwoWheelerManager(List<ParkingSpot> listSpots) {
        super(listSpots);
    }
}
