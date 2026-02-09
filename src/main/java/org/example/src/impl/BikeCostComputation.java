package org.example.src.impl;

import org.example.src.CostComputation;

public class BikeCostComputation implements CostComputation {
    @Override
    public Long generateHourlyBasedCost(Long hours,Integer price) {
        return hours * price;
    }
}
