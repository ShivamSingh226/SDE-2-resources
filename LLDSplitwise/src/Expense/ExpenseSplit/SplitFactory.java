package Expense.ExpenseSplit;

public class SplitFactory {
    public static ExpenseSplitStrategy create(ExpenseSplitType type){
        switch (type){
            case EQUAL ->  {
                return new EqualSplitStrategy();
            }
            case UNEQUAL ->  {
                return new UnequalSplitStrategy();
            }
            case PERCENTAGE ->   {
                return new PercentageSplitStrategy();
            }
            default ->  {
                return null;
            }
        }

    }
}
