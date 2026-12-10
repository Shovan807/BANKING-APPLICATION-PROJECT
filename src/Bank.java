import java.util.ArrayList;
import java.util.List;

public class Bank {

    private List<Account> accountList;
    private int nextAccountNumber = 1001;

    public Bank(List<Account> accounts) {

        accountList = new ArrayList<>(accounts);

        for (Account account : accountList) {

            try {
                int number = Integer.parseInt(account.getAccountNumber());

                if (number >= nextAccountNumber) {
                    nextAccountNumber = number + 1;
                }

            } catch (NumberFormatException e) {
                // Ignore non-numeric account numbers.
            }
        }
    }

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

    public List<Account> listAccounts() {
        return accountList;
    }
}