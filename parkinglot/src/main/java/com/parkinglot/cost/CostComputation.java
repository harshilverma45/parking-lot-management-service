package com.parkinglot.cost;

import com.parkinglot.entity.Ticket;

public interface CostComputation {
    double computeFee(Ticket ticket);
}
