package com.parkinglot.repository;

import com.parkinglot.entity.ParkingSpot;
import com.parkinglot.Enums.VehicleType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ParkingSpotRepository extends JpaRepository<ParkingSpot, Long> {
    Optional<ParkingSpot> findFirstBySpotTypeAndEmptyTrueOrderByParkingSpotIdAsc(VehicleType spotType);
    /*
     * This is equivalent to,
     *
     * SELECT *
        FROM parking_spot
        WHERE spot_type = :vt
        AND empty = true
        ORDER BY parking_spot_id ASC
        LIMIT 1;

        OR

      * @Query("SELECT p.parkingSpotId FROM ParkingSpot p
          WHERE p.spotType = :type
          AND p.empty = true
          ORDER BY p.parkingSpotId ASC LIMIT 1")
        Long findFirstSpotId(...);
     */

}
