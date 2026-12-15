package Processor;

import Entities.ATMMachine;

public class FiveHundredProcessor extends CashWithdrawalProcessor{
    public FiveHundredProcessor(CashWithdrawalProcessor nextWithdrawalProcessor) {
        super(nextWithdrawalProcessor);
    }
    @Override
    public void withdraw(ATMMachine atmMachine,int amount){
        int required=amount/500;
        int remaining=amount%500;

        if(required<= atmMachine.getNoOfFiveHundredNotes()){
            atmMachine.setNoOfFiveHundredNotes(atmMachine.getNoOfFiveHundredNotes()-required);
        }else{
            remaining=remaining+(required- atmMachine.getNoOfFiveHundredNotes())*500;
            atmMachine.setNoOfFiveHundredNotes(0);
        }
        if(remaining!=0){
            super.withdraw(atmMachine,amount);
        }
    }
}
