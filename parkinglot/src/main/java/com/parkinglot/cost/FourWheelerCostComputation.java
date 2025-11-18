package com.parkinglot.cost;

import com.parkinglot.entity.Ticket;

public class FourWheelerCostComputation implements CostComputation {
    @Override
    public double computeFee(Ticket ticket) {
        long millis = System.currentTimeMillis() - ticket.getEntryTime().getTime();
        double hours = Math.ceil(millis / 3600000.0);
        double pricePerHour = ticket.getParkingSpot().getPrice();
        return hours * pricePerHour;
    }
}
