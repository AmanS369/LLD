package org.example.src;

import org.example.entity.ParkingSpot;
import org.example.entity.Ticket;
import org.example.entity.Vehicle;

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
