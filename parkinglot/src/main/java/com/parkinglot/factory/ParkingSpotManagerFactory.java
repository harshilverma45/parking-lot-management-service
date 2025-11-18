package com.parkinglot.factory;

import com.parkinglot.Enums.VehicleType;
import com.parkinglot.manager.FourWheelerManager;
import com.parkinglot.manager.ParkingSpotManager;
import com.parkinglot.manager.TwoWheelerManager;

public class ParkingSpotManagerFactory {

    private static final TwoWheelerManager TWO = new TwoWheelerManager();
    private static final FourWheelerManager FOUR = new FourWheelerManager();

    public static ParkingSpotManager getManager(VehicleType type) {
        if (type == null) throw new IllegalArgumentException("VehicleType required");
        switch (type) {
            case TWO_WHEELER: return TWO;
            case FOUR_WHEELER: return FOUR;
            default: throw new IllegalArgumentException("Unsupported type: " + type);
        }
    }
}
