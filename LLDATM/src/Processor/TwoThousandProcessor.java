package Processor;

import Entities.ATMMachine;

public class TwoThousandProcessor extends CashWithdrawalProcessor{

    public TwoThousandProcessor(CashWithdrawalProcessor nextCashWithdrawalProcessor){
        super(nextCashWithdrawalProcessor);

    }
    @Override
    public void withdraw(ATMMachine atmMachine,int amount){
        int required =amount/2000;
        int remaining =amount%2000;
        if(required <=atmMachine.getNoOfTwoThousandNotes()){
            atmMachine.setNoOfTwoThousandNotes(atmMachine.getNoOfTwoThousandNotes()- required);
        }else if(required >atmMachine.getNoOfTwoThousandNotes()){
            remaining = remaining + (required- atmMachine.getNoOfTwoThousandNotes())*2000;
            atmMachine.setNoOfTwoThousandNotes(0);
        }
        if(remaining!=0){
            super.withdraw(atmMachine,amount);
        }
    }


}
