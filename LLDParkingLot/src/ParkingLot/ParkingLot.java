package ParkingLot;

import Entities.Ticket;
import Entities.Vehicle;
import Payment.Payment;

public class ParkingLot {
    Building building;
    EntryGate entryGate;
    ExitGate exitGate;
    public ParkingLot(Building building, EntryGate entryGate, ExitGate exitGate){
        this.building = building;
        this.entryGate = entryGate;
        this.exitGate = exitGate;
    }
    public Ticket vehicleArrives(Vehicle vehicle){
        return entryGate.generateTicket(building,vehicle);
    }
    public void vehicleExits(Ticket ticket, Payment payment){
        exitGate.exitTheVehicle(ticket,payment,building);
    }
}
