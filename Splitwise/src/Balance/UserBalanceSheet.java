package Balance;

import java.util.HashMap;
import java.util.Map;

public class UserBalanceSheet {
    Map<String,Balance> user2balance;
    // balance with other users
    double totalPayment;
    double totalPaymentShare; // how much he owes from total payment
    double totalAmountOwed;
    double totalAmountReceivable;

    public UserBalanceSheet() {
        user2balance = new HashMap<>();
        totalPaymentShare = 0;
        totalPayment=0;
        totalAmountOwed = 0;
        totalAmountReceivable = 0;
    }

    public Map<String, Balance> getUser2balance() {
        return user2balance;
    }

    public double getTotalPaymentShare() {
        return totalPaymentShare;
    }

    public void setTotalYourExpense(double totalPaymentShare) {
        this.totalPaymentShare = totalPaymentShare;
    }

    public double getTotalYouOwe() {
        return totalAmountOwed;
    }

    public void setTotalYouOwe(double totalAmountOwed) {
        this.totalAmountOwed = totalAmountOwed;
    }

    public double getTotalYouGetBack() {
        return totalAmountReceivable;
    }

    public void setTotalYouGetBack(double totalAmountReceivable) {
        this.totalAmountReceivable = totalAmountReceivable;
    }

    public double getTotalPayment() {
        return totalPayment;
    }

    public void setTotalPayment(double totalPayment) {
        this.totalPayment = totalPayment;
    }


}
