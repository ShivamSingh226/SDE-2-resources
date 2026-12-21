package pricing;

import Entities.Ticket;

public interface PricingStrategy{
    double calculatePrice(Ticket ticket);
}
