package State;

import Entities.ATMCard;
import Entities.ATMMachine;
import Processor.CashWithdrawalProcessor;
import Processor.FiveHundredProcessor;
import Processor.OneHundredProcessor;
import Processor.TwoThousandProcessor;

public class CashWithdrawalState extends State{
    CashWithdrawalState(){
        System.out.println("Please enter the amount you want to withdraw");
    }

    @Override
    public void cashWithdraw(ATMCard atmCard, ATMMachine atmMachine,int amount){
        System.out.println("The amount you want to withdraw is "+amount);
        System.out.println("This ATM has available balance as: "+atmMachine.getAvailableCash());
        System.out.println("Your bank balance is: "+atmCard.getBankAccount().getAvailableBalance());
        if(amount>atmMachine.getAvailableCash()){
            System.out.println("Amount to be withdrawn is more than available balance in the ATM");
            exitATM(atmMachine);
        }
        else if(amount>atmCard.getBankAccount().getAvailableBalance()){
            System.out.println("Amount to be withdrawn is less than available balance in your account");
            exitATM(atmMachine);
        }else{
            atmCard.getBankAccount().withdraw(amount);
            atmMachine.setAvailableCash(atmMachine.getAvailableCash()-amount);
            CashWithdrawalProcessor cwp=new TwoThousandProcessor(new FiveHundredProcessor(new OneHundredProcessor(null)));
            cwp.withdraw(atmMachine,amount);
            System.out.println("THE ATM balance is: "+atmMachine.getAvailableCash());
            System.out.println("Your bank balance is: "+atmCard.getBankAccount().getAvailableBalance());
            System.out.println("The amount has been withdrawn is: "+amount);
            exitATM(atmMachine);
        }

    }
    @Override
    public void exitATM(ATMMachine atmMachine){
        returnCard();
        System.out.println("Exiting ATM");
        atmMachine.setCurrentState(new IdleState());
    }
    @Override
    public void returnCard(){
        System.out.println("Please take your Card. Visit Again!");
    }
}
