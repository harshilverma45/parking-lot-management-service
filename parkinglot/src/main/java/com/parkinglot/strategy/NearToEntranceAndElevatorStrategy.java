package com.parkinglot.strategy;

import com.parkinglot.entity.ParkingSpot;
import com.parkinglot.entity.Vehicle;

import java.util.List;
import java.util.Optional;

public class NearToEntranceAndElevatorStrategy implements ParkingStrategy {
    @Override
    public Optional<ParkingSpot> chooseSpot(List<ParkingSpot> candidates, Vehicle vehicle, Integer entranceGateNumber) {
        // more advanced - here we still choose first empty for simplicity
        return candidates.stream().filter(ParkingSpot::isEmpty).findFirst();
    }
}
