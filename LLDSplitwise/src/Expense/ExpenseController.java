package Expense;

import Balance.BalanceSheetController;
import Expense.ExpenseSplit.ExpenseSplitStrategy;
import Expense.ExpenseSplit.ExpenseSplitType;
import Expense.ExpenseSplit.Split;
import Expense.ExpenseSplit.SplitFactory;
import User.User;

import java.util.List;

public class ExpenseController {
    BalanceSheetController balanceSheetController;
    public ExpenseController() {
        this.balanceSheetController = new BalanceSheetController();
    }
    public Expense create(List<Split> splitDetails, ExpenseSplitType expenseSplitType, String expenseId, String expenseName, double expenseAmount, User paidByUser) {
        ExpenseSplitStrategy expenseSplit = SplitFactory.create(expenseSplitType);
        assert expenseSplit != null;
        expenseSplit.validateSplit(splitDetails, expenseAmount);
        balanceSheetController.updateBalanceSheet(paidByUser,splitDetails, expenseAmount);

        return new Expense(splitDetails,expenseSplitType,expenseId,expenseAmount,paidByUser,expenseName);
    }
}
