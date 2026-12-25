package Balance;

import java.util.HashMap;
import java.util.Map;

public class UserExpenseBalanceSheet {
    private final Map<String, Balance> friendBalances = new HashMap<>();
    private double totalExpense = 0;
    private double totalPaid = 0;
    private double totalOwe = 0;
    private double totalGetBack = 0;

    public Map<String, Balance> getFriendBalances() {
        return friendBalances;
    }

    public double getTotalExpense() { return totalExpense; }
    public void addTotalExpense(double amount) { this.totalExpense += amount; }

    public double getTotalPaid() { return totalPaid; }
    public void addTotalPaid(double amount) { this.totalPaid += amount; }

    public double getTotalOwe() { return totalOwe; }
    public void addTotalOwe(double amount) { this.totalOwe += amount; }

    public double getTotalGetBack() { return totalGetBack; }
    public void addTotalGetBack(double amount) { this.totalGetBack += amount; }
}