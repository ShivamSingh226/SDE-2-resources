package Payment;

public class UPIPayment implements Payment {
    @Override
    public boolean pay(double amount) {
        System.out.println("Amount to pay: " + amount);
        return true;
    }
}
