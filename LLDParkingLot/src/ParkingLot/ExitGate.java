package ParkingLot;

import Entities.Ticket;
import Payment.Payment;
import pricing.CostComputation;

public class ExitGate {
    CostComputation costComputation;
    public ExitGate(CostComputation costComputation){
        this.costComputation = costComputation;
    }
public void exitTheVehicle(Ticket ticket, Payment payment, Building building){
    double amount=costComputation.computePrice(ticket);
    boolean success=payment.pay(amount);
    if(!success){
        System.out.println("Payment failed");
        throw new RuntimeException("Payment failed, Exit Denied");
    }
    building.release(ticket);
    System.out.println("Payment successful,gate opened");
}
}
