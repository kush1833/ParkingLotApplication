package service;

import exception.InvalidTicketException;
import exception.ParkingSpotUnavailableException;
import model.ParkingSpot;
import model.Ticket;
import model.VehicleType;

import java.util.*;

public class ParkingLotOrchestrator {
    private final List<ParkingSpot> parkingSpots;
    private final Map<String, Ticket> issuedTickets;
    private final Set<String> usedParkingSpots;
    private final PricingStrategy pricingStrategy;
    private final long priceInCents;

    public ParkingLotOrchestrator(List<ParkingSpot> parkingSpots,
                                  long priceInCents,
                                  PricingStrategy pricingStrategy) {
        this.parkingSpots = parkingSpots;
        this.issuedTickets = new HashMap<>();
        this.priceInCents = priceInCents;
        this.usedParkingSpots = new HashSet<>();
        this.pricingStrategy = pricingStrategy;
    }

    private ParkingSpot getAvailableParkingSpot(VehicleType vehicleType) throws ParkingSpotUnavailableException {
        return parkingSpots.stream()
                .filter(spot -> !usedParkingSpots.contains(spot.getId()) && spot.getType().name().equals(vehicleType.name()))
                .findFirst()
                .orElseThrow(() -> new ParkingSpotUnavailableException("No Spot Available for vehicle type: " + vehicleType));
    }

    /**
     * This method returns a Ticket Id if slot available else exception
     * @param vehicleType type of vehicle entering parking lot
     * @return ticket id
     * @throws ParkingSpotUnavailableException when parking spot for vehicle type is not available
     */
    public String enter(VehicleType vehicleType) throws ParkingSpotUnavailableException {
        ParkingSpot parkingSpot = getAvailableParkingSpot(vehicleType);
        Ticket ticket = new Ticket(parkingSpot.getId());
        issuedTickets.put(ticket.getId(), ticket);
        usedParkingSpots.add(parkingSpot.getId());
        return ticket.getId();
    }

    /**
     * This method returns total amount to be paid on exit
     * @param ticketId ticket id assigned at the time of entry
     * @return total amount to be paid
     * @throws InvalidTicketException if a wrong ticket is provided
     */
    public long exit(String ticketId) throws InvalidTicketException {
        if(issuedTickets.containsKey(ticketId)) {
            Ticket ticket = issuedTickets.get(ticketId);
            long totalPrice = pricingStrategy.calculateTotalCost(ticket.getIssueTime(), priceInCents);
            issuedTickets.remove(ticketId);
            usedParkingSpots.remove(ticket.getParkingSpotId());
            return totalPrice;
        } else {
            throw new InvalidTicketException(String.format("Ticket : %s is invalid", ticketId));
        }
    }
}
