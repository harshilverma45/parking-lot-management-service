package com.parkinglot.dto;

import com.parkinglot.Enums.PaymentMode;

public class PayRequest {
    private Long ticketId;
    private PaymentMode paymentMode;

    public Long getTicketId() {
        return ticketId;
    }

    public PaymentMode getPaymentMode() {
        return paymentMode;
    }

}

