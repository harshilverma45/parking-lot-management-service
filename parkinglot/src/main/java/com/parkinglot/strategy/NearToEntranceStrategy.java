package com.parkinglot.strategy;

import com.parkinglot.entity.ParkingSpot;
import com.parkinglot.entity.Vehicle;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;


public class NearToEntranceStrategy implements ParkingStrategy {
    @Override
    public Optional<ParkingSpot> chooseSpot(List<ParkingSpot> candidates, Vehicle vehicle, Integer entranceGateNumber) {
        return candidates.stream().filter(ParkingSpot::isEmpty).findFirst();
    }
}
