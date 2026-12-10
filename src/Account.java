import java.util.ArrayList;
import java.util.List;

public class Account {

    private String accountNumber;
    private String holderName;
    private AccountType accountType;
    private double balance;

    private static final double MIN_SAVINGS_BALANCE = 1000.0;

    private List<Transaction> transactions = new ArrayList<>();

    public Account(String accountNumber, String holderName,
                   AccountType accountType, double balance) {

        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.accountType = accountType;
        this.balance = balance;
    }

    public Account() {

    }

    public boolean deposit(double amount) {

        if (!Double.isFinite(amount) || amount <= 0 ||
                !Double.isFinite(balance + amount)) {
            return false;
        }

        balance += amount;

        transactions.add(
                new Transaction(TransactionType.DEPOSIT, amount)
        );

        return true;
    }

    public boolean withdraw(double amount) {

        if (!Double.isFinite(amount) || amount <= 0 || amount > balance) {
            return false;
        }

        if (accountType == AccountType.SAVINGS &&
                balance - amount < MIN_SAVINGS_BALANCE) {
            return false;
        }

        balance -= amount;

        transactions.add(
                new Transaction(TransactionType.WITHDRAWAL, amount)
        );

        return true;
    }
    public static boolean transferFunds(
            Account fromAccount,
            Account toAccount,
            double amount) {

        if (fromAccount == null || toAccount == null) {
            return false;
        }

        if (fromAccount == toAccount) {
            return false;
        }

        if (!Double.isFinite(amount) || amount <= 0) {
            return false;
        }

        if (!Double.isFinite(fromAccount.balance) ||
                !Double.isFinite(toAccount.balance)) {
            return false;
        }

        if (amount > fromAccount.balance) {
            return false;
        }


        if (fromAccount.accountType == AccountType.SAVINGS &&
                fromAccount.balance - amount < MIN_SAVINGS_BALANCE) {
            return false;
        }

        if (!Double.isFinite(toAccount.balance + amount)) {
            return false;
        }

        // Create transaction records
        Transaction withdrawal =
                new Transaction(TransactionType.WITHDRAWAL, amount);

        Transaction deposit =
                new Transaction(TransactionType.DEPOSIT, amount);


        fromAccount.balance -= amount;
        toAccount.balance += amount;


        fromAccount.transactions.add(withdrawal);
        toAccount.transactions.add(deposit);

        return true;
    }
    public void printStatement() {

        System.out.println("\n--- TRANSACTION STATEMENT ----");

        if (transactions.isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }

        for (Transaction transaction : transactions) {

            System.out.println("Type: " + transaction.getType());

            System.out.println("Amount: " +
                    String.format("%.2f", transaction.getAmount()));

            System.out.println("Date: " + transaction.getTimestamp());

            System.out.println("-----");
        }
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