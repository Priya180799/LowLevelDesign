package Split;

import java.util.List;

public class UnequalSplitStrategy implements SplitStrategy {
    @Override
    public void validateExpense(List<Split> splits, double amount){
        double total= 0;
        for(Split split: splits){
            total+= split.getAmountOwed();
        }
        if(total!=amount) {
            throw new IllegalArgumentException("Invalid expense added");
        }
    }

}