package com.parkinglot.cost;

import com.parkinglot.Enums.VehicleType;

public class CostComputationFactory {
    public static CostComputation getComputation(VehicleType vt) {
        switch (vt) {
            case TWO_WHEELER: return new TwoWheelerCostComputation();
            case FOUR_WHEELER: return new FourWheelerCostComputation();
            default: throw new IllegalArgumentException("Unsupported: " + vt);
        }
    }
}
