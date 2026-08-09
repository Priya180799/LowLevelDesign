package User;

public class User {
    String id;
    String name;
    UserBalanceSheet userBalanceSheet;

    public User(String id, String name) {
        this.id = id;
        this.name = name;
        userBalanceSheet = new userBalanceSheet();
    }

    public String getUserId() {
        return id;
    }

    public UserBalanceSheet getUserBalanceSheet() {
        return userBalanceSheet;
    }
}
