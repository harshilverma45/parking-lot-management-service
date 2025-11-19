package com.parkinglot.serviceImpl;

import com.parkinglot.entity.ParkingSpot;
import com.parkinglot.entity.Ticket;
import com.parkinglot.entity.Vehicle;
import com.parkinglot.Enums.VehicleType;
import com.parkinglot.exception.ParkingFullException;
import com.parkinglot.repository.ParkingSpotRepository;
import com.parkinglot.repository.VehicleRepository;
import com.parkinglot.service.ManageTicketService;
import com.parkinglot.service.ManageVehicleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ManageVehicleServiceImpl implements ManageVehicleService {

    @Autowired
    private VehicleRepository vehicleRepository;

    @Autowired
    private ParkingSpotRepository parkingSpotRepository;

    @Autowired
    private ManageTicketService ticketService;

    @Override
    @Transactional
    public Ticket findSpaceAndBook(Vehicle vehicle, Integer entranceGateNumber) {
        if (vehicle == null || vehicle.getVehicleType() == null) {
            throw new IllegalArgumentException("Vehicle and vehicle type required");
        }

        Vehicle existing = vehicleRepository.findByVehicleNumber(vehicle.getVehicleNumber());
        if (existing == null) {
            existing = vehicleRepository.save(vehicle);
        } else {
            if (existing.getVehicleType() != vehicle.getVehicleType()) {
                existing.setVehicleType(vehicle.getVehicleType());
                existing = vehicleRepository.save(existing);
            }
        }

        VehicleType vt = existing.getVehicleType();

        ParkingSpot spot = parkingSpotRepository
                .findFirstBySpotTypeAndEmptyTrueOrderByParkingSpotIdAsc(vt)
                .orElseThrow(() -> new ParkingFullException("No parking available for " + vt));

        boolean parked = spot.parkVehicle(existing);
        if (!parked) {
            throw new ParkingFullException("Failed to park vehicle. Spot already taken.");
        }

        parkingSpotRepository.save(spot);

        return ticketService.generateTicketForVehicle(existing, spot);
    }
}
