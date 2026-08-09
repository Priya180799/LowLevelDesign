package Expense;

import Split.Split;
import Split.SplitStrategy;

public class ExpenseController {
    BalanceSheetController balanceSheetController;

    ExpenseController(){}
    balanceSheetController = new BalanceSheetController();
    }

    public Expense createExpense(String id, String name, double amount,
                                 List<Split> splits, SplitType splitType, User paidBy) {

        SplitStrategy splitStrategy = SplitFactory.getStrategy(splitType);
        if (splitStrategy == null) {
            throw new NullPointerException("splitStrategy can't be null");
            return null;
        }
        splitStrategy.validateExpense(splits,amount);
        Expense expense = new Expense(id, amount, name, paidBy, splitType, splits);
        balanceSheetController.updateUserBalanceSheet(paidBy, splits, amount);

        return expense;
    }

}
