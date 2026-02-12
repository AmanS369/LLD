package org.example.parkingLot.entity;

import org.example.parkingLot.enumClass.VehicleEnum;

public class ParkingSpot {
    Integer spotId;
    Boolean isAvailable;
    VehicleEnum vehicleType;
    Integer price;
    Vehicle vehicle;
    public ParkingSpot(Integer spotId,VehicleEnum vehicleType,Integer price){
        this.isAvailable=true;
        this.spotId=spotId;
        this.vehicleType=vehicleType;
        this.price=price;
    }

    public VehicleEnum getVehicleType(){
        return vehicleType;
    }

    public Vehicle getVehicle(){
        return vehicle;
    }

    public Integer getPrice(){
        return price;
    }

    public void assignVehicle(Vehicle vehicle){
        isAvailable=false;
        this.vehicle = vehicle;
    }

    public void removeVehicle(){
        isAvailable=true;
        this.vehicle = null;
    }

    public Boolean getIsAvailable(){
        return  isAvailable;
    }

    public Integer getId() {
        return spotId;
    }
    public boolean isAvailable(){
        return isAvailable;
    }

}
