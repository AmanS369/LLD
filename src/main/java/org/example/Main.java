package org.example;

import org.example.entity.ParkingFloor;
import org.example.entity.ParkingSpot;
import org.example.entity.Ticket;
import org.example.entity.Vehicle;
import org.example.enumClass.VehicleEnum;
import org.example.src.EntryManager;
import org.example.src.ExitManager;
import org.example.src.ParkingManager;

import java.util.Arrays;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
        public static void main(String[] args) {

            // ---------- Create Spots ----------
            ParkingSpot s1 = new ParkingSpot(1, VehicleEnum.CAR, 20);
            ParkingSpot s2 = new ParkingSpot(2, VehicleEnum.CAR, 20);
            ParkingSpot s3 = new ParkingSpot(3, VehicleEnum.BIKE, 10);
            ParkingSpot s4 = new ParkingSpot(4, VehicleEnum.BIKE, 10);

            // ---------- Floors ----------
            ParkingFloor f1 = new ParkingFloor(1, Arrays.asList(s1, s3));
            ParkingFloor f2 = new ParkingFloor(2, Arrays.asList(s2, s4));

            List<ParkingFloor> floors = Arrays.asList(f1, f2);

            // ---------- Managers ----------
            ParkingManager parkingManager = new ParkingManager(floors);
            EntryManager entryManager = new EntryManager(parkingManager);
            ExitManager exitManager = new ExitManager(parkingManager);

            // ---------- Vehicles ----------
            Vehicle car1 = new Vehicle(1001L, VehicleEnum.CAR);
            Vehicle car2 = new Vehicle(1002L, VehicleEnum.CAR);
            Vehicle bike1 = new Vehicle(2001L, VehicleEnum.BIKE);
            Vehicle bike2 = new Vehicle(2002L, VehicleEnum.BIKE);
            Vehicle truck = new Vehicle(2003L, VehicleEnum.TRUCK); // overflow test

            System.out.println("---- ENTRY TEST ----");

            Ticket t1 = entryManager.generateNewTicket(car1);
            Ticket t2 = entryManager.generateNewTicket(car2);
            Ticket t3 = entryManager.generateNewTicket(bike1);
            Ticket t4 = entryManager.generateNewTicket(bike2);

            // No spot should be available now for BIKE
            Ticket t5 = entryManager.generateNewTicket(truck);

            System.out.println("\n---- EXIT TEST ----");

            Long cost1 = exitManager.checkout(t1);
            System.out.println("Cost Paid Car1: " + cost1);

            System.out.println("\n---- REUSE SPOT TEST ----");

            // Now truck should get spot freed by car1? NO because type mismatch
            // Try new CAR
            Vehicle car3 = new Vehicle(1003L, VehicleEnum.CAR);
            Ticket t6 = entryManager.generateNewTicket(car3);

            System.out.println("\n---- FINAL EXIT ----");
            exitManager.checkout(t2);
            exitManager.checkout(t3);
            exitManager.checkout(t4);
        }
    }