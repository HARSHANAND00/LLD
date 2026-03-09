package ParkingLot.Strategy.Payment;

import ParkingLot.model.Ticket;

public class CashPayment implements PaymentStrategy {
    public boolean processPayment(Ticket ticket, double amount) {
        System.out.println("Paid ₹" + amount + " for ticket " + ticket.getTicketId() + " via Cash.");
        return true;
    }
}
