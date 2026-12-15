package Entities;

public class User {
    ATMCard atmCard;
    String name;
    BankAccount bankAccount;
    public User(String name, BankAccount bankAccount, ATMCard atmCard) {
        this.atmCard = atmCard;
        this.name = name;
        this.bankAccount = bankAccount;
    }

    public ATMCard getAtmCard() {
        return atmCard;
    }

    public void setAtmCard(ATMCard atmCard) {
        this.atmCard = atmCard;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BankAccount getBankAccount() {
        return bankAccount;
    }

    public void setBankAccount(BankAccount bankAccount) {
        this.bankAccount = bankAccount;
    }
}
