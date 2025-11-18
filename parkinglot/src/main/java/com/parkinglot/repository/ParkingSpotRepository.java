package com.parkinglot.repository;

import com.parkinglot.entity.ParkingSpot;
import com.parkinglot.Enums.VehicleType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ParkingSpotRepository extends JpaRepository<ParkingSpot, Long> {
    Optional<ParkingSpot> findFirstBySpotTypeAndEmptyTrueOrderByParkingSpotIdAsc(VehicleType spotType);
}
