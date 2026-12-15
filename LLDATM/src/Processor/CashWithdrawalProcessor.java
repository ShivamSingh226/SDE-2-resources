package Processor;

import Entities.ATMMachine;

public abstract class CashWithdrawalProcessor {
    CashWithdrawalProcessor nextCashWithdrawalProcessor;
    public CashWithdrawalProcessor(CashWithdrawalProcessor nextCashWithdrawalProcessor) {
        this.nextCashWithdrawalProcessor=nextCashWithdrawalProcessor;
    }
    public void withdraw(ATMMachine atmMachine,int amount){
        if(this.nextCashWithdrawalProcessor!=null){
            this.nextCashWithdrawalProcessor.withdraw(atmMachine,amount);
        }
    }

}
