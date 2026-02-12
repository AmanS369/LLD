package org.example.parkingLot.src;

import org.example.parkingLot.entity.ParkingSpot;
import org.example.parkingLot.entity.Ticket;
import org.example.parkingLot.entity.Vehicle;

import java.time.LocalDateTime;
import java.util.Random;

public class EntryManager {
    ParkingManager parkingManager;
    public EntryManager(ParkingManager parkingManager){
        this.parkingManager = parkingManager;
    }

    public Ticket generateNewTicket(Vehicle vehicle){
        Random rand = new Random();
        int num = rand.nextInt(10000);
        LocalDateTime currentTime = LocalDateTime.now();
        ParkingSpot spot = parkingManager.parkVehicle(vehicle);
        if(spot==null){
            System.out.println("Cannot generate ticket no parking available");
            return null;
        }
        return new Ticket(currentTime,vehicle, num,spot);
    }
}
