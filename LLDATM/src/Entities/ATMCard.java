package Entities;

public class ATMCard {
    private final String atmId;
    private int atmPin;
    private BankAccount bankAccount;
    public ATMCard(String atmId) {
        this.atmId = atmId;
    }

    public BankAccount getBankAccount() {
        return bankAccount;
    }

    public void setBankAccount(BankAccount bankAccount) {
        this.bankAccount = bankAccount;
    }

    public String getAtmId() {
        return atmId;
    }

    public int getAtmPin() {
        return atmPin;
    }

    public void setAtmPin(int atmPin) {
        this.atmPin = atmPin;
    }
}
