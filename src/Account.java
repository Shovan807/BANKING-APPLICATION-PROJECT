public class Account {

    private  String accountNumber;
    private  String holderName;
    private AccountType accountType;
    private double balance;

    private static final double MIN_SAVINGS_BALANCE = 1000.0;

    public Account(String accountNumber, String holderName,
                   AccountType accountType, double balance) {

        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.accountType = accountType;
        this.balance = balance;
    }
    //deposit
    public boolean deposit(double amount) {

        if (!Double.isFinite(amount) || amount <= 0 ||
                !Double.isFinite(balance + amount)) {
            return false;
        }

        balance += amount;
        return true;
    }
    //withdraw
    public boolean withdraw(double amount) {

        if (!Double.isFinite(amount) || amount <= 0 || amount > balance) {
            return false;
        }


        if (accountType == AccountType.SAVINGS &&
                balance - amount < MIN_SAVINGS_BALANCE) {
            return false;
        }

        balance -= amount;
        return true;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getHolderName() {
        return holderName;
    }

    public AccountType getAccountType() {
        return accountType;
    }

    public double getBalance() {
        return balance;
    }
}