package State;

import Entities.ATMCard;
import Entities.ATMMachine;

public class BalanceEnquiryState extends State {
    BalanceEnquiryState(){
        System.out.println("Checking your current Balance, please wait...");
    }

    @Override
    public void checkBalance(ATMCard atmCard, ATMMachine atmMachine){
        System.out.println("Your current balance is: "+atmCard.getBankAccount().getAvailableBalance());

        exitATM(atmMachine);
    }

    @Override
    public void exitATM(ATMMachine atmMachine){
        System.out.println("Your transaction has been completed");
        returnCard();
        atmMachine.setCurrentState(new IdleState());
    }
    @Override
    public void returnCard(){
        System.out.println("Please take your card");
    }
}
