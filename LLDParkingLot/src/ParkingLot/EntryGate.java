package ParkingLot;

import Entities.Ticket;
import Entities.Vehicle;

public class EntryGate {
    public Ticket generateTicket(Building building,Vehicle vehicle){
        return building.allocate(vehicle);
    }
}
