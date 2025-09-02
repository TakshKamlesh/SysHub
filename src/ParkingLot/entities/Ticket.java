package ParkingLot.entities;

import java.time.LocalDateTime;

public class Ticket {
    public long getEntrytime() {
        return entrytime;
    }

    public void setEntrytime(long entrytime) {
        this.entrytime = entrytime;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    public ParkingSpot getParkingSpot() {
        return parkingSpot;
    }

    public void setParkingSpot(ParkingSpot parkingSpot) {
        this.parkingSpot = parkingSpot;
    }

    private long entrytime;
    private Vehicle vehicle;
    private ParkingSpot parkingSpot;
}
