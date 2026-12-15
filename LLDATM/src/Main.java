import Entities.ATMCard;
import Entities.ATMMachine;
import Entities.BankAccount;
import Entities.User;
import State.IdleState;
import Enum.TransactionType;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
ATMMachine atmMachine;
User user;
ATMCard atmCard;
void main() {
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.
    initialize();
    user=createUser();
    System.out.println("The current status is "+atmMachine.getCurrentState().toString());
    atmMachine.getCurrentState().enterCard(atmCard,atmMachine);
    System.out.println("The current status is "+atmMachine.getCurrentState().toString());
    atmMachine.getCurrentState().enterPin(user.getAtmCard(), atmMachine, 112211);
    System.out.println("The current status is "+atmMachine.getCurrentState().toString());
    atmMachine.getCurrentState().checkTransactionType(atmCard,atmMachine, TransactionType.CASH_WITHDRAWAL);
    System.out.println("The current status is "+atmMachine.getCurrentState().toString());
    atmMachine.getCurrentState().cashWithdraw(atmCard,atmMachine,5000);
    System.out.println("The current status is "+atmMachine.getCurrentState().toString());
}
void initialize() {
    atmMachine=new ATMMachine(new IdleState());
    atmMachine.setAvailableCash(10000);
    atmMachine.setNoOfFiveHundredNotes(10);
    atmMachine.setNoOfOneHundredNotes(10);
    atmMachine.setNoOfTwoThousandNotes(2);


}
User createUser(){
    user=new User("User-1",null,null);
    user.setAtmCard(createATMCard());
    return user;
}
ATMCard createATMCard(){
    atmCard=new ATMCard("VISA");
    atmCard.setAtmPin(112211);
    atmCard.setBankAccount(createBankAccount());
    return atmCard;
}
BankAccount createBankAccount() {
    BankAccount bankAccount=new BankAccount();
    bankAccount.setAvailableBalance(10000);
    return bankAccount;
}
