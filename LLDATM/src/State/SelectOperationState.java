package State;

import Entities.ATMCard;
import Entities.ATMMachine;
import Enum.TransactionType;

public class SelectOperationState extends State{
    public SelectOperationState() {
        System.out.println("Please select your transaction type: ");
    }
    @Override
    public void checkTransactionType(ATMCard atmCard, ATMMachine atmMachine, TransactionType txnType){
        switch (txnType){
            case CASH_WITHDRAWAL:
                System.out.println("Entering CASH_WITHDRAWAL");
                atmMachine.setCurrentState(new CashWithdrawalState());
                break;
            case BALANCE_ENQUIRY:
                System.out.println("Entering BALANCE_ENQUIRY");
                atmMachine.setCurrentState(new BalanceEnquiryState());
                break;

            default:
                System.out.println("Invalid transaction type");
                exitATM(atmMachine);
                break;
        }

    }
    @Override
    public void exitATM(ATMMachine atmMachine){
        System.out.println("Exiting ATM due to incorrect transaction type");
    }
}
