package Expense;

import Expense.ExpenseSplit.ExpenseSplitType;
import Expense.ExpenseSplit.Split;
import User.User;

import java.util.List;

public class Expense {
    List<Split> splitDetails;
    ExpenseSplitType expenseSplitType;
    String expenseName;
    double expenseAmount;
    User paidByUser;
    String expenseId;
    public Expense(List<Split> splitDetails,ExpenseSplitType expenseSplitType,String expenseName,double expenseAmount,User paidByUser,String expenseId){
        this.splitDetails = splitDetails;
        this.expenseSplitType = expenseSplitType;
        this.expenseName = expenseName;
        this.expenseAmount = expenseAmount;
        this.paidByUser = paidByUser;
        this.expenseId = expenseId;

    }
}
