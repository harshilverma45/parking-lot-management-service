package com.parkinglot.controller;

import com.parkinglot.cost.CostComputation;
import com.parkinglot.cost.CostComputationFactory;
import com.parkinglot.entity.Ticket;
import com.parkinglot.Enums.PaymentMode;
import com.parkinglot.service.ManageTicketService;
import com.parkinglot.payment.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/exit")
public class ExitController {

    @Autowired
    private ManageTicketService ticketService;

    @Autowired
    private PaymentService paymentService;

    @PostMapping("/pay")
    public ResponseEntity<?> payAndExit(@RequestParam Long ticketId,
                                        @RequestParam PaymentMode paymentMode) {
        Ticket ticket = ticketService.findById(ticketId);
        if (ticket == null) {
            return ResponseEntity.badRequest().body("Invalid ticket id");
        }
        if (ticket.isClosed()) {
            return ResponseEntity.badRequest().body("Ticket already closed");
        }
        CostComputation cc = CostComputationFactory.getComputation(ticket.getVehicle().getVehicleType());
        double fee = cc.computeFee(ticket);

        boolean paid = paymentService.pay(fee, paymentMode);
        if (!paid) {
            return ResponseEntity.status(402).body("Payment failed");
        }

        ticketService.closeTicket(ticket, fee);
        ticket.getParkingSpot().removeVehicle();

        return ResponseEntity.ok("Payment successful. Fee=" + fee);
    }
}
