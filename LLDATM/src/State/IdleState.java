package State;

import Entities.ATMCard;
import Entities.ATMMachine;

public class IdleState extends State {
    @Override
    public void enterCard(ATMCard atmCard, ATMMachine atmMachine) {
        System.out.println("Card has been inserted");
        atmMachine.setCurrentState(new HasCardState());
    }
}
