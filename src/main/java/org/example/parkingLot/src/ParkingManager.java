package org.example.parkingLot.src;

import org.example.parkingLot.entity.ParkingFloor;
import org.example.parkingLot.entity.ParkingSpot;
import org.example.parkingLot.entity.Vehicle;
import org.example.parkingLot.enumClass.VehicleEnum;

import java.util.*;

public class ParkingManager {

    Map<VehicleEnum, Queue<ParkingSpot>> availableSpotsMap = new HashMap<>();

    public ParkingManager(List<ParkingFloor> parkingFloorList){

        for (VehicleEnum type : VehicleEnum.values()) {
            availableSpotsMap.put(type, new LinkedList<>());
        }
        for (ParkingFloor floor : parkingFloorList) {
            for (ParkingSpot spot : floor.getParkingSpotList()) {
                if (spot.isAvailable()) {
                    availableSpotsMap
                            .get(spot.getVehicleType())
                            .offer(spot);
                }
            }
        }
    }

    public ParkingSpot parkVehicle(Vehicle vehicle){
        VehicleEnum type = vehicle.getVehicleType();
        Queue<ParkingSpot> queue = availableSpotsMap.get(type);

        if(queue == null || queue.isEmpty()){
            System.out.println("Parking Spot not Available");
            return null;
        }

        ParkingSpot spot = queue.poll();
        spot.assignVehicle(vehicle);
        System.out.println("Parking Spot allotted to vehicle"+vehicle.getVehicleNumber());
        return spot;
    }


    public void unParkVehicle(ParkingSpot spot){
        Vehicle v = spot.getVehicle();
        spot.removeVehicle();

        availableSpotsMap
                .get(spot.getVehicleType())
                .offer(spot);

        System.out.println("Freed spot from vehicle " + v.getVehicleNumber());
    }




}
