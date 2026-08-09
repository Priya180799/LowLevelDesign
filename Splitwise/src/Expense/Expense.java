package Expense;

import Split.Split;
import java.util.List;

public class Expense {
    String id;
    String name;
    List<Split> splits;
    User paidBy;
    double amount;
    SplitType splitType;

    public Expense(String id, double amount, String name,
                   User paidBy, SplitType splitType, List<Split> splits) {

        this.id = id;
        this.amount = amount;
        this.name = name;
        this.paidBy = paidBy;
        this.splitType = splitType;
        this.splits.addAll(splits);

    }

}
