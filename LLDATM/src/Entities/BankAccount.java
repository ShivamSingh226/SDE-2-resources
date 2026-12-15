package Entities;

public class BankAccount {
    int availableBalance;

    public void withdraw(int amount){
        this.availableBalance = this.availableBalance - amount;
    }
    public int getAvailableBalance(){
        return this.availableBalance;
    }

    public void setAvailableBalance(int availableBalance) {
        this.availableBalance = availableBalance;
    }
}
