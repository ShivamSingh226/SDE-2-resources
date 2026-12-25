import Balance.BalanceSheetController;
import Expense.ExpenseSplit.Split;
import Expense.ExpenseSplit.ExpenseSplitType;
import Group.Group;
import Group.GroupController;
import User.User;
import User.UserController;

import java.util.ArrayList;
import java.util.List;

UserController userController = new UserController();
GroupController groupController = new GroupController();
BalanceSheetController balanceSheetController = new BalanceSheetController();

void main() {
    setupUserAndGroup();

    // Step 1: Add members to the group
    Group group = groupController.getGroup("G1001");
    group.addMember(userController.getUser("U2001"));
    group.addMember(userController.getUser("U3001"));

    // Step 2: Create expenses inside the group
    List<Split> splits = new ArrayList<>();
    splits.add(new Split(userController.getUser("U1001"), 300));
    splits.add(new Split(userController.getUser("U2001"), 300));
    splits.add(new Split(userController.getUser("U3001"), 300));
    group.createExpense("Exp1001", "Breakfast", 900, splits, ExpenseSplitType.EQUAL, userController.getUser("U1001"));

    List<Split> splits2 = new ArrayList<>();
    splits2.add(new Split(userController.getUser("U1001"), 400));
    splits2.add(new Split(userController.getUser("U2001"), 100));
    group.createExpense("Exp1002", "Lunch", 500, splits2, ExpenseSplitType.UNEQUAL, userController.getUser("U2001"));

    // Step 3: Print balance sheets
    for (User user : userController.getAllUsers()) {
        balanceSheetController.showBalanceSheetOfUser(user);
    }
}

void setupUserAndGroup() {
    addUsersToSplitwiseApp();
    User user1 = userController.getUser("U1001");
    groupController.createNewGroup("G1001", "Outing with Friends", user1);
}

void addUsersToSplitwiseApp() {
    userController.addUser(new User("U1001", "User1"));
    userController.addUser(new User("U2001", "User2"));
    userController.addUser(new User("U3001", "User3"));
}