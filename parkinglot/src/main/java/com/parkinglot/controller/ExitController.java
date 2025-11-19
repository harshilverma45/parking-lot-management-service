package com.parkinglot.controller;

import com.parkinglot.Enums.PaymentMode;
import com.parkinglot.dto.PayRequest;
import com.parkinglot.service.ManageTicketService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/exit")
public class ExitController {

    @Autowired
    private ManageTicketService ticketService;

    @PostMapping("/pay")
    public ResponseEntity<String> payAndExit(@RequestBody PayRequest request) {

        String result = ticketService.payAndExit(
                request.getTicketId(),
                request.getPaymentMode());
        return ResponseEntity.ok(result);
    }

}
