package Balance;

public class Balance {
    private double amountOwe;  // toPay
    private double amountGetBack; // toReceive

    public double getAmountOwe() {
        return amountOwe;
    }

    public void addAmountOwe(double amount) {
        this.amountOwe += amount;
    }

    public double getAmountGetBack() {
        return amountGetBack;
    }

    public void addAmountGetBack(double amount) {
        this.amountGetBack += amount;
    }
}