package User;

import Balance.UserExpenseBalanceSheet;

public class User {
    String name;
    String userId;
    UserExpenseBalanceSheet userExpenseBalanceSheet;
    public User(String userId, String name) {
        this.userId = userId;
        this.name = name;
        this.userExpenseBalanceSheet = new UserExpenseBalanceSheet();
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public UserExpenseBalanceSheet getUserExpenseBalanceSheet() {
        return userExpenseBalanceSheet;
    }

    public void setUserExpenseBalanceSheet(UserExpenseBalanceSheet userExpenseBalanceSheet) {
        this.userExpenseBalanceSheet = userExpenseBalanceSheet;
    }
}
