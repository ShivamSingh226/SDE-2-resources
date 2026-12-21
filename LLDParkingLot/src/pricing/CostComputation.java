package pricing;

import Entities.Ticket;

public class CostComputation {
    PricingStrategy strategy;
    public CostComputation(PricingStrategy strategy){
        this.strategy = strategy;
    }
    public double computePrice(Ticket ticket){
        return strategy.calculatePrice(ticket);
    }
}
