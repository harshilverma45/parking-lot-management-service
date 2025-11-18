package com.parkinglot.controller;

import com.parkinglot.entity.Ticket;
import com.parkinglot.entity.Vehicle;
import com.parkinglot.service.ManageVehicleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/entrance")
public class EntranceController {

    @Autowired
    private ManageVehicleService vehicleService;

    @PostMapping("/park")
    public ResponseEntity<?> park(@RequestBody Vehicle vehicle,
                                  @RequestParam(required = false, defaultValue = "1") Integer entranceGateNumber) {
        try {
            Ticket ticket = vehicleService.findSpaceAndBook(vehicle, entranceGateNumber);
            return ResponseEntity.ok(ticket);
        } catch (IllegalStateException ex) {
            return ResponseEntity.status(409).body(ex.getMessage());
        }
    }
}
