package State;

import Entities.ATMCard;
import Entities.ATMMachine;

public class HasCardState extends State {
    public HasCardState() {
        System.out.println("Please enter your Card Pin");
    }
    @Override
    public void enterPin(ATMCard atmCard, ATMMachine atmMachine,int atmPin) {
        boolean isCorrectPinEntered = atmCard.getAtmPin() == atmPin;
        if(isCorrectPinEntered) {
            System.out.println("Please select your operation");
            atmMachine.setCurrentState(new SelectOperationState());

        }else{
            System.out.println("Invalid Card Pin");
            exitATM(atmMachine);
        }
    }
    @Override
    public void exitATM(ATMMachine atmMachine) {
        returnCard();
        System.out.println("Your transaction has been declined due to incorrect Card Pin");
        atmMachine.setCurrentState(new IdleState());
    }
    @Override
    public void returnCard() {
        System.out.println("Please take your card");
    }

}
