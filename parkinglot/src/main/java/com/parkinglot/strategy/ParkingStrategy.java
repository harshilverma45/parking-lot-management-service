package com.parkinglot.strategy;

import com.parkinglot.entity.ParkingSpot;
import com.parkinglot.entity.Vehicle;

import java.util.List;
import java.util.Optional;

public interface ParkingStrategy {

    Optional<ParkingSpot> chooseSpot(List<ParkingSpot> candidates, Vehicle vehicle, Integer entranceGateNumber);
}
