package Split;

import java.util.List;

public class EqualSplitStrategy implements SplitStrategy {
        @Override
        public void validateExpense(List<Split> splits, double amount){
                double part= amount/splits.size();
                for(Split split: splits){
                    if(split.getAmountOwed()!=part) {
                        throw new IllegalArgumentException("Invalid expense added");
                    }
                }
        }

}
