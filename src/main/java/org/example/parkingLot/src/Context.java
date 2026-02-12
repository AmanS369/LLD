package org.example.parkingLot.src;

import org.example.parkingLot.enumClass.VehicleEnum;
import org.example.parkingLot.src.impl.BikeCostComputation;
import org.example.parkingLot.src.impl.CarCostComputation;
import org.example.parkingLot.src.impl.TruckCostComputation;

import java.util.HashMap;
import java.util.Map;

public class Context {
    private static final Map<VehicleEnum, CostComputation> strategyMap = new HashMap<>();

    static {
        strategyMap.put(VehicleEnum.BIKE, new BikeCostComputation());
         strategyMap.put(VehicleEnum.CAR, new CarCostComputation());
        strategyMap.put(VehicleEnum.TRUCK, new TruckCostComputation());
    }

    public static CostComputation getStrategy(VehicleEnum type) {
        return strategyMap.get(type);
    }
}
