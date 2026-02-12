package org.example.parkingLot.entity;

import java.util.List;

public class ParkingFloor {
    Integer parkingFloor;
    List<ParkingSpot> parkingSpotList;

    public ParkingFloor(Integer floor,List<ParkingSpot> parkingSpotList){
        this.parkingFloor = floor;
        this.parkingSpotList = parkingSpotList;
    }

    public List<ParkingSpot> getParkingSpotList(){
        return parkingSpotList;
    }
    public void addNewParkingSpot(ParkingSpot spot){
        parkingSpotList.add(spot);
        System.out.println("Successfully added the parking spot with ID "+spot.getId());
    }

    public void removeParkingSpot(ParkingSpot spot){
        boolean removed = parkingSpotList.removeIf(p -> p.getId().equals(spot.getId()));
        if (removed) {
            System.out.println("Removed the parking spot with ID " + spot.getId());
        }
    }

    public Integer getFloor(){
        return parkingFloor;
    }

}
