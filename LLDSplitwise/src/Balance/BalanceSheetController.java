package Balance;

import Expense.ExpenseSplit.Split;
import User.User;


import java.util.List;
import java.util.Map;


public class BalanceSheetController {
    public void updateBalanceSheet(User payer, List<Split> splits, double totalAmount) {
        UserExpenseBalanceSheet payerSheet = payer.getUserExpenseBalanceSheet();
        payerSheet.addTotalPaid(totalAmount);
        for (Split split : splits) {
            User participant = split.getUser();
            double share = split.getAmountOwe();
            if (payer.getUserId().equals(participant.getUserId())) {
                payerSheet.addTotalExpense(share);
            } else {
                payerSheet.addTotalGetBack(share);
                Balance payerEntry = payerSheet.getFriendBalances().computeIfAbsent(participant.getUserId(), id -> new Balance());// ? Look what it does
                payerEntry.addAmountGetBack(share);

                // Participant
                UserExpenseBalanceSheet participantSheet = participant.getUserExpenseBalanceSheet();
                participantSheet.addTotalOwe(share);
                participantSheet.addTotalExpense(share);
                Balance participantEntry = participantSheet.getFriendBalances().computeIfAbsent(payer.getUserId(), id -> new Balance());
                participantEntry.addAmountOwe(share);

            }

        }
    }

    public void showBalanceSheetOfUser(User user) {
        UserExpenseBalanceSheet sheet = user.getUserExpenseBalanceSheet();
        System.out.println("---------------------------------------");
        System.out.println("Balance sheet of user: " + user.getUserId());
        System.out.println("Total Expense:  " + sheet.getTotalExpense());
        System.out.println("Total Paid:     " + sheet.getTotalPaid());
        System.out.println("Total Get Back: " + sheet.getTotalGetBack());
        System.out.println("Total Owe:      " + sheet.getTotalOwe());

        for(Map.Entry<String, Balance> entry: sheet.getFriendBalances().entrySet()) {
            Balance balance = entry.getValue();
            System.out.println("------------------------------------");
            System.out.println("Friend balance of user: " + entry.getKey());
            System.out.println(" | You will get Back from him: "+balance.getAmountGetBack());
            System.out.println(" You owe him "+balance.getAmountOwe());
        }
        System.out.println("-----------------------------------");
    }
}
