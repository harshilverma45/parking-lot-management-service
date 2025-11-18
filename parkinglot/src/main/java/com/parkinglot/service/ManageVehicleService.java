package com.parkinglot.service;

import com.parkinglot.entity.Ticket;
import com.parkinglot.entity.Vehicle;

public interface ManageVehicleService {
    Ticket findSpaceAndBook(Vehicle vehicle, Integer entranceGateNumber);
}
