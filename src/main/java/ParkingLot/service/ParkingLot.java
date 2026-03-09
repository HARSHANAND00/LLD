package ParkingLot.service;

import ParkingLot.Factory.PaymentStrategyFactory;
import ParkingLot.Factory.PricingStrategyFactory;
import ParkingLot.Strategy.Pricing.EventBasedPricingStrategy;
import ParkingLot.Strategy.Pricing.PricingStrategy;
import ParkingLot.enums.PaymentMode;
import ParkingLot.enums.PaymentStrategyType;
import ParkingLot.enums.VehicleType;
import ParkingLot.model.ParkingFloor;
import ParkingLot.model.ParkingSpot;
import ParkingLot.model.Ticket;
import ParkingLot.model.Vehicle;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class ParkingLot {
    public final HashMap<String, ParkingFloor> floors = new HashMap<>();
    public final HashMap<String, Ticket> tickets = new HashMap<>();
    public static final ParkingLot INSTANCE= new ParkingLot();
    public final PricingStrategy pricingStrategy = new PricingStrategyFactory().get(PaymentStrategyType.EVENT_BASED);
    public void addFloor(ParkingFloor floor){
        this.floors.put(floor.getId(),floor);
        return;
    }
    public static ParkingLot getInstance(){
        return INSTANCE;
    }
    public Ticket parkVehicle(Vehicle vehicle, LocalDateTime EntryTime){
        for(Map.Entry<String,ParkingFloor> floor:this.floors.entrySet()){
            ParkingSpot spot = floor.getValue().findSpots(vehicle);
            String ticketId = UUID.randomUUID().toString();
            if(spot!=null){
                Ticket t= Ticket.builder().ticketId(ticketId).floorId(floor.getValue().getId()).spotId(spot.getId()).entryTime(EntryTime).vehicle(vehicle).build();
                tickets.put(t.getTicketId(),t);
                return t;
            }
        }
        System.out.println("No spot available for vehicle type: " + vehicle.getType());
        return null;
    }
    public void unParkVehicle(String ticketId, LocalDateTime leavingTime, PaymentMode paymentMode){
        Ticket ticket = tickets.get(ticketId);
        double amount = pricingStrategy.calculatePrice(ticket.getVehicle().getType(), ticket.getEntryTime(),leavingTime);
        PaymentProcessor paymentProcessor = new PaymentProcessor(PaymentStrategyFactory.get(paymentMode));
        if(!paymentProcessor.pay(ticket,amount)){
            System.out.println("Vehicle cannot exit. Payment unsuccessful.");
            return;
        }
        this.tickets.remove(ticket.getTicketId());
        ParkingSpot spot = floors.get(ticket.getFloorId()).getSpots().get(ticket.getSpotId());
        spot.vacate();
        System.out.println("Vehicle exited. Fee charged: ₹" + amount);
    }
    public void printStatus() {
        floors.forEach((floorId, floor) -> {
            System.out.println("Floor: " + floorId);
            floor.getSpots().values().forEach(spot -> {
                System.out.println(" Spot " + spot.getId() + " [" + spot.getVehicleType() + "] - " + (spot.isOccupied() ? "Occupied" : "Free"));
            });
        });
    }
}
