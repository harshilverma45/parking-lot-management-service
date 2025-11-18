package com.parkinglot.manager;

import com.parkinglot.Enums.VehicleType;

public class TwoWheelerManager extends ParkingSpotManager {

    public TwoWheelerManager() {
        super(VehicleType.TWO_WHEELER, 60);
    }
}
