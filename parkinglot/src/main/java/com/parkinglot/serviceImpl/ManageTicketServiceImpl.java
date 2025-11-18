package com.parkinglot.serviceImpl;

import com.parkinglot.entity.ParkingSpot;
import com.parkinglot.entity.Ticket;
import com.parkinglot.entity.Vehicle;
import com.parkinglot.repository.TicketRepository;
import com.parkinglot.service.ManageTicketService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class ManageTicketServiceImpl implements ManageTicketService {

    @Autowired
    private TicketRepository ticketRepository;

    @Override
    public Ticket generateTicketForVehicle(Vehicle vehicle, ParkingSpot parkingSpot) {
        Ticket ticket = new Ticket();
        ticket.setVehicle(vehicle);
        ticket.setParkingSpot(parkingSpot);
        ticket.setEntryTime(new Date());
        ticket.setClosed(false);
        ticket.setFee(0.0);
        return ticketRepository.save(ticket);
    }

    @Override
    public Ticket findById(Long ticketId) {
        return ticketRepository.findById(ticketId).orElse(null);
    }

    @Override
    public Ticket closeTicket(Ticket ticket, double fee) {
        ticket.setFee(fee);
        ticket.setExitTime(new Date());
        ticket.setClosed(true);
        return ticketRepository.save(ticket);
    }
}
