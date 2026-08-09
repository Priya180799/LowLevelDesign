package Split;

import java.util.List;

public interface SplitStrategy {
    // strategy pattern
    public default void validateExpense(List<Split> splits, double amount){

    }

}
