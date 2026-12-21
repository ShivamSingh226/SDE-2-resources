package ParkingLot;

import Entities.ParkingSpot;
import Entities.Ticket;
import Entities.Vehicle;
import pricing.CostComputation;

import java.util.List;

public class Building {
    private final List<ParkingLevel> parkingLevels;
    public Building(List<ParkingLevel> parkingLevels, CostComputation costComputation) {
        this.parkingLevels = parkingLevels;
    }
    public Ticket allocate(Vehicle vehicle){
        for(ParkingLevel parkingLevel : parkingLevels){
            if(parkingLevel.hasAvailability(vehicle.getVehicleType())){
                ParkingSpot spot=parkingLevel.park(vehicle.getVehicleType());
                if(spot != null){
                    Ticket ticket =new Ticket(vehicle,parkingLevel,spot);
                    System.out.println("Ticket is generated for " +vehicle  + " at ParkingLevel "+parkingLevel + " at spot "+spot);
                    return ticket;
                }
            }

        }
        throw new RuntimeException("Parking is full");
    }
    public void release(Ticket ticket){
        ticket.getLevel().unPark(ticket.getVehicle().getVehicleType(),ticket.getSpot());
    }
}
