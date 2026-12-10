import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Bank bank = new Bank();

        while (true) {

            System.out.println("\n BANK MENU ");
            System.out.println("1. Open account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. List accounts");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            int num = sc.nextInt();
            sc.nextLine();

            switch (num) {

                case 1: {
                    System.out.print("Enter the name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter account type (SAVINGS/CURRENT): ");
                    String type = sc.nextLine();

                    try {
                        AccountType accountType =
                                AccountType.valueOf(type.trim().toUpperCase());

                        Account account = bank.openAccount(name, accountType);

                        System.out.println("Account created successfully!");
                        System.out.println("Account Number: " + account.getAccountNumber());
                        System.out.println("Account Type: " + account.getAccountType());

                    } catch (IllegalArgumentException e) {
                        System.out.println("Invalid account type! Please enter SAVINGS or CURRENT.");
                    }

                    break;
                }

                case 2: {
                    System.out.print("Enter account number: ");
                    String accountNumber = sc.nextLine();

                    Account account = bank.findAccount(accountNumber);

                    if (account == null) {
                        System.out.println("Account not found.");
                        break;
                    }

                    System.out.print("Enter how much money you want to deposit: ");
                    double money = sc.nextDouble();
                    sc.nextLine();

                    if (account.deposit(money)) {
                        System.out.println("Deposit successful!");
                        System.out.println("Updated Balance: " +
                                String.format("%.2f", account.getBalance()));
                    } else {
                        System.out.println("Deposit rejected. Enter a valid positive amount.");
                    }

                    break;
                }

                case 3: {
                    System.out.print("Enter account number: ");
                    String accountNumber = sc.nextLine();

                    Account account = bank.findAccount(accountNumber);

                    if (account == null) {
                        System.out.println("Account not found.");
                        break;
                    }

                    System.out.print("Enter how much money you want to withdraw: ");
                    double rupees = sc.nextDouble();
                    sc.nextLine();

                    if (account.withdraw(rupees)) {
                        System.out.println("Withdrawal successful!");
                        System.out.println("Updated Balance: " +
                                String.format("%.2f", account.getBalance()));
                    } else {
                        System.out.println("Withdrawal rejected. Invalid amount or insufficient balance.");
                    }

                    break;
                }

                case 4: {
                    System.out.println("\n ACCOUNT LIST ");

                    for (Account account : bank.listAccounts()) {

                        System.out.println("Account Number: " + account.getAccountNumber());
                        System.out.println("Holder Name: " + account.getHolderName());
                        System.out.println("Account Type: " + account.getAccountType());
                        System.out.println("Balance: " +
                                String.format("%.2f", account.getBalance()));
                        System.out.println("---");
                    }

                    break;
                }

                case 5:
                    System.out.println("Thank you for using our bank!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}