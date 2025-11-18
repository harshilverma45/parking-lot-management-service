package com.parkinglot.manager;

import com.parkinglot.entity.ParkingSpot;
import com.parkinglot.Enums.VehicleType;
import java.util.ArrayList;
import java.util.List;

public abstract class ParkingSpotManager {
    protected List<ParkingSpot> parkingSpots = new ArrayList<>();
    protected VehicleType type;

    public ParkingSpotManager(VehicleType type, int count) {
        this.type = type;
        initializeSpots(count);
    }

    private void initializeSpots(int count) {
        for (int i = 0; i < count; i++) {
            int price;
            if (type == VehicleType.TWO_WHEELER) {
                price = 5;
            } else {
                price = 20;
            }

            ParkingSpot spot = new ParkingSpot(type, price);

            parkingSpots.add(spot);
        }
    }

    public List<ParkingSpot> getAllSpots() {
        return parkingSpots;
    }

    public ParkingSpot findAvailableSpot() {
        return parkingSpots.stream()
                .filter(ParkingSpot::isEmpty)
                .findFirst()
                .orElse(null);
    }
}
