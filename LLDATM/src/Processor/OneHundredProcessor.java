package Processor;

import Entities.ATMMachine;

public class OneHundredProcessor extends CashWithdrawalProcessor{
    public OneHundredProcessor(CashWithdrawalProcessor nextCashWithdrawalProcessor) {
        super(nextCashWithdrawalProcessor);
    }
    @Override
    public void withdraw(ATMMachine atmMachine,int amount){
        int required=amount/100;
        int remaining=amount%100;
        if(required<=atmMachine.getNoOfOneHundredNotes()){
            atmMachine.setNoOfOneHundredNotes(atmMachine.getNoOfOneHundredNotes()-required);
        }else{
            remaining+=(required-atmMachine.getNoOfOneHundredNotes())*100;
            atmMachine.setNoOfOneHundredNotes(0);
        }
        if(remaining!=0){
            System.out.println("Please enter valid amount!");
        }
    }
}
