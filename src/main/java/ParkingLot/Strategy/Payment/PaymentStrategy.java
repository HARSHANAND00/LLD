package ParkingLot.Strategy.Payment;

import ParkingLot.model.Ticket;

public interface PaymentStrategy {
    boolean processPayment(Ticket ticket, double amount);
}
