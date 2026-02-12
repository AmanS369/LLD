package org.example.parkingLot.src;

import org.example.parkingLot.entity.ParkingSpot;
import org.example.parkingLot.entity.Ticket;
import org.example.parkingLot.entity.Vehicle;

import java.time.LocalDateTime;

public class ExitManager {
    ParkingManager parkingManager;

    public ExitManager(ParkingManager parkingManager){
        this.parkingManager = parkingManager;
    }
    public Long checkout(Ticket ticket){
        LocalDateTime endTime = LocalDateTime.now().plusHours(399);
        ticket.setEndTime(endTime);
        Vehicle vehicle = ticket.getVehicle();

        ParkingSpot spot = ticket.getSpot();
        parkingManager.unParkVehicle(spot);

        long hour = Math.max(1, ticket.getTotalDuration());
        CostComputation costComputation = Context.getStrategy(vehicle.getVehicleType());
        if(costComputation == null){
            throw new RuntimeException("No pricing strategy found");
        }
        Long cost = costComputation.generateHourlyBasedCost(hour,spot.getPrice());
        System.out.println("Total hour:  "+hour+"total cost: "+cost+"vehicle number: "+vehicle.getVehicleNumber());
        return cost;
    }
}
