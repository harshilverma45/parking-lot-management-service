package com.parkinglot.serviceImpl;

import com.parkinglot.Enums.PaymentMode;
import com.parkinglot.cost.CostComputation;
import com.parkinglot.cost.CostComputationFactory;
import com.parkinglot.entity.ParkingSpot;
import com.parkinglot.entity.Ticket;
import com.parkinglot.entity.Vehicle;
import com.parkinglot.exception.PaymentFailedException;
import com.parkinglot.exception.TicketAlreadyClosedException;
import com.parkinglot.exception.TicketNotFoundException;
import com.parkinglot.payment.PaymentService;
import com.parkinglot.repository.TicketRepository;
import com.parkinglot.service.ManageTicketService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class ManageTicketServiceImpl implements ManageTicketService {

    @Autowired
    private TicketRepository ticketRepository;

    @Autowired
    private PaymentService paymentService;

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
    public Ticket
    closeTicket(Ticket ticket, double fee) {
        ticket.setFee(fee);
        ticket.setExitTime(new Date());
        ticket.setClosed(true);
        return ticketRepository.save(ticket);
    }

    @Override
    public String payAndExit(Long ticketId, PaymentMode paymentMode) {

        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() -> new TicketNotFoundException("Ticket not found with id: " + ticketId));

        if (ticket.isClosed()) {
            throw new TicketAlreadyClosedException("Ticket already closed for id: " + ticketId);
        }

        CostComputation cc = CostComputationFactory
                .getComputation(ticket.getVehicle().getVehicleType());
        double fee = cc.computeFee(ticket);

        boolean paid = paymentService.pay(fee, paymentMode);
        if (!paid) {
            throw new PaymentFailedException(
                    "Payment failed for ticket id: " + ticketId + " using mode " + paymentMode
            );
        }

        closeTicket(ticket, fee);
        ticket.getParkingSpot().removeVehicle();

        return "Payment successful. Fee=" + fee;
    }
}
