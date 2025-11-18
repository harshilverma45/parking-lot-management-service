package com.parkinglot.payment;

import com.parkinglot.Enums.PaymentMode;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    public boolean pay(double amount, PaymentMode mode) {
        if (mode == PaymentMode.CARD) {
            return amount >= 0;
        } else if (mode == PaymentMode.CASH) {
            return true;
        }
        return false;
    }
}
