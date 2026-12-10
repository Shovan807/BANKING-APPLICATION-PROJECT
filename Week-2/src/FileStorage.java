import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileStorage {

    public static void saveAccounts(List<Account> accounts, String path) {

        try(BufferedWriter writer=new BufferedWriter(new FileWriter(path))){
            // all accounts need to save the file
            for(Account account:accounts){
                writer.write(
                        account.getAccountNumber() + "," +
                                account.getHolderName() + "," +
                                account.getBalance() + "," +
                                account.getAccountType()
                );
                writer.newLine();
            }
            System.out.println("Accounts saved successfully.");
        } catch (Exception e) {
            System.out.println("Error saving accounts: " + e.getMessage());
        }

    }

    public static List<Account> loadAccounts(String path) {

        List<Account> accounts = new ArrayList<>();

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(path))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",", -1);

                if (data.length != 4) {
                    throw new IOException("Invalid account data.");
                }

                String accountNumber = data[0];
                String name = data[1];
                double balance = Double.parseDouble(data[2]);
                AccountType accountType = AccountType.valueOf(data[3]);

                if (accountNumber.isBlank() || name.isBlank()
                        || !Double.isFinite(balance) || balance < 0) {
                    throw new IOException("Invalid account values.");
                }

                Account account = new Account(
                        accountNumber, name, accountType, balance
                );

                accounts.add(account);
            }

            System.out.println("Accounts loaded successfully!");

        } catch (IOException | RuntimeException e) {

            System.out.println("No valid saved account data found. Starting with zero accounts.");

            accounts.clear();
        }

        return accounts;
    }
}

