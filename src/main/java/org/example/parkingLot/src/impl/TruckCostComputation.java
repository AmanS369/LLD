package org.example.parkingLot.src.impl;

import org.example.parkingLot.src.CostComputation;

public class TruckCostComputation implements CostComputation {
    @Override
    public Long generateHourlyBasedCost(Long hours,Integer price) {
        return hours * price;
    }
}
