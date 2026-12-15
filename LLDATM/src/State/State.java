package State;

import Entities.ATMCard;
import Entities.ATMMachine;
import Enum.TransactionType;
public abstract class State {
    public void enterCard(ATMCard atmCard, ATMMachine atmMachine){
        System.out.println("Entering Card");
    };
    public void enterPin(ATMCard atmCard, ATMMachine atmMachine,int atmPin){
        System.out.println("Entering Pin");
    };
    public void checkTransactionType(ATMCard atmCard, ATMMachine atmMachine, TransactionType txnType){
        System.out.println("Checking Transaction Type");
    };
    public void checkBalance(ATMCard atmCard, ATMMachine atmMachine){
        System.out.println("Checking Balance");
    };
    public void cashWithdraw(ATMCard atmCard, ATMMachine atmMachine,int withdrawAmount){
        System.out.println("Cash Withdrawal");
    };
    public void returnCard(){
        System.out.println("Returning Card");
    };
    public void exitATM(ATMMachine atmMachine){
        System.out.println("Exiting Card");
    };
}
