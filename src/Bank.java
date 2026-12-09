import java.util.ArrayList;
import java.util.List;

public class Bank {

    ArrayList<Account> accountList = new ArrayList<>();

    private int nextAccountNumber = 1001;

    public Account openAccount(String name, AccountType accountType) {

        String accountNumber = String.valueOf(nextAccountNumber++);

        Account account = new Account(
                accountNumber, name, accountType, 0.0
        );

        accountList.add(account);

        return account;
    }

    public Account findAccount(String accountNumber) {

        for (Account account : accountList) {

            if (account.getAccountNumber().equals(accountNumber)) {
                return account;
            }
        }

        return null;
    }

    public ArrayList<Account> listAccounts() {
        return accountList;
    }
}