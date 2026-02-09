package org.example.entity;

import org.example.enumClass.VehicleEnum;

import java.time.LocalDateTime;
import java.time.Duration;


public class Ticket {
    LocalDateTime startTime;
    Vehicle vehicle;
    LocalDateTime endTime;
    Integer ticketId;
    ParkingSpot spot;

    public Ticket(LocalDateTime startTime,Vehicle vehicle,Integer ticketId,ParkingSpot spot){
        this.vehicle = vehicle;
        this.startTime =startTime;
        this.ticketId = ticketId;
        this.spot = spot;
    }

    public void setEndTime(LocalDateTime endTime){
        this.endTime = endTime;
    }

    public ParkingSpot getSpot(){
        return spot;
    }

    public long getTotalDuration(){
        if(endTime==null){
            System.out.println("NO endtime defined");
            return 0;
        }
        return Duration.between(startTime, endTime).toHours();
    }

    public Vehicle getVehicle(){
        return vehicle;
    }
}
