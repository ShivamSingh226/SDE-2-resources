package Expense.ExpenseSplit;

import java.util.List;

public class EqualSplitStrategy implements ExpenseSplitStrategy{
    @Override
    public void validateSplit(List<Split> splits, double totalAmount) {
        double splitAmount = totalAmount/splits.size();
        for(Split split : splits){
            if(split.getAmountOwe()!=splitAmount){
                throw new RuntimeException("Amount not equal to split amount");
            }
        }
    }
}
