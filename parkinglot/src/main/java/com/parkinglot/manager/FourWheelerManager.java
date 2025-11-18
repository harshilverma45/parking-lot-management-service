package com.parkinglot.manager;

import com.parkinglot.Enums.VehicleType;

public class FourWheelerManager extends ParkingSpotManager {

    public FourWheelerManager() {
        super(VehicleType.FOUR_WHEELER, 40);
    }
}
