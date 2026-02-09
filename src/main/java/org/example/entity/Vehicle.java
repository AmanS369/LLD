package org.example.entity;

import org.example.enumClass.VehicleEnum;

public class Vehicle {
    Long vehicleNumber;
    VehicleEnum vehicleType;

    public Vehicle(Long vehicleNumber,VehicleEnum vehicleType){
        this.vehicleNumber = vehicleNumber;
        this.vehicleType=vehicleType;
    }

    public VehicleEnum getVehicleType(){
        return vehicleType;
    }
    public Long getVehicleNumber(){
        return vehicleNumber;
    }

}
