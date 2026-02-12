package org.example.parkingLot.enumClass;

public enum VehicleEnum {
    BIKE("BIKE"),
    CAR("CAR"),
    TRUCK("TRUCK");
    public String vehicle;
    VehicleEnum(String vehicle) {
        this.vehicle = vehicle;
    }
    public String getVehicleType(){
        return vehicle;
    }
}
