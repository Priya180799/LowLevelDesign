package Expense;

import Split.EqualSplitStrategy;
import Split.SplitStrategy;
import Split.UnequalSplitStrategy;

import static Expense.SplitType.EQUAL;
import static Expense.SplitType.UNEQUAL;

public class SplitFactory {
    public static SplitStrategy getStrategy (SplitStrategy splitStrategy){
        switch(splitStrategy){
            case EQUAL :
                return new EqualSplitStrategy();
            case UNEQUAL :
                return new UnequalSplitStrategy();
            default :
                return null;

        }
    }
}
