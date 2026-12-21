package pricing;

import Entities.Ticket;

public class FixedPricingStrategy implements PricingStrategy{
    @Override
    public double calculatePrice(Ticket ticket){
        return 100.0;
    }
}
