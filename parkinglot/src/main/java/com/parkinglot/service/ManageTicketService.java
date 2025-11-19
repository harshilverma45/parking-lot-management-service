package com.parkinglot.service;

import com.parkinglot.Enums.PaymentMode;
import com.parkinglot.entity.ParkingSpot;
import com.parkinglot.entity.Ticket;
import com.parkinglot.entity.Vehicle;

public interface ManageTicketService {
    public Ticket generateTicketForVehicle(Vehicle vehicle, ParkingSpot parkingSpot);

    Ticket findById(Long ticketId);

    Ticket closeTicket(Ticket ticket, double fee);

    String payAndExit(Long ticketId, PaymentMode paymentMode);
}
