package ParkingLot.service;

import ParkingLot.Strategy.Payment.PaymentStrategy;
import ParkingLot.enums.PaymentStatus;
import ParkingLot.model.Ticket;

public class PaymentProcessor {
    PaymentStrategy paymentStrategy;
    PaymentProcessor(PaymentStrategy paymentStrategy){
        this.paymentStrategy=paymentStrategy;
    }
    public boolean pay(Ticket ticket,double amount){
        boolean success= paymentStrategy.processPayment(ticket,amount);
        if(success){
            ticket.setPaymentStatus(PaymentStatus.SUCCESS);
        }
        else{
            ticket.setPaymentStatus(PaymentStatus.FAILURE);
            System.out.println("payment failure for the ticket "+ticket.getTicketId());
        }
        return success;
    }
}
