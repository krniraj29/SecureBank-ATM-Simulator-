import java.util.HashMap;
import java.util.Scanner;

public class ATMSimulator {
    public static void main(String[] args) {
        Bank bank = new Bank();
        bank.add(new Account("101", "1234", 5000));
        bank.add(new Account("102", "4321", 10000));
        new ATM(bank).start();
    }
}

class Account {
    private String number;
    private String pin;
    private double balance;

    Account(String number, String pin, double balance) {
        this.number = number;
        this.pin = pin;
        this.balance = balance;
    }

    String getNumber() { return number; }
    double getBalance() { return balance; }
    boolean checkPin(String input) { return pin.equals(input); }

    boolean deposit(double amount) {
        if (amount <= 0) return false;
        balance += amount;
        return true;
    }

    boolean withdraw(double amount) {
        if (amount <= 0 || amount > balance) return false;
        balance -= amount;
        return true;
    }
}

// Stores all accounts and finds them by account number.
class Bank {
    private HashMap<String, Account> accounts = new HashMap<>();

    void add(Account a) { accounts.put(a.getNumber(), a); }
    Account find(String number) { return accounts.get(number); }
}

// Handles login and the menu.
class ATM {
    private Bank bank;
    private Scanner sc = new Scanner(System.in);

    ATM(Bank bank) { this.bank = bank; }

    void start() {
        Account account = login();
        if (account == null) {
            System.out.println("Too many wrong attempts.");
            return;
        }
        while (true) {
            System.out.println("\n1.Balance  2.Deposit  3.Withdraw  4.Exit");
            String choice = sc.nextLine();
            switch (choice) {
                case "1":
                    System.out.println("Balance: " + account.getBalance());
                    break;
                case "2":
                    System.out.println(account.deposit(readAmount()) ? "Deposited." : "Invalid amount.");
                    break;
                case "3":
                    System.out.println(account.withdraw(readAmount()) ? "Please take your cash." : "Invalid amount or low balance.");
                    break;
                case "4":
                    System.out.println("Thank you!");
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    // it just Allows 3 attempts. Returns null if all fail.
    private Account login() {
        for (int i = 0; i < 3; i++) {
            System.out.print("Account number: ");
            String number = sc.nextLine();
            System.out.print("PIN: ");
            String pin = sc.nextLine();
            Account a = bank.find(number);
            if (a != null && a.checkPin(pin)) return a;
            System.out.println("Wrong details.");
        }
        return null;
    }

        private double readAmount() {
        System.out.print("Amount: ");
        try {
            double amount = Double.parseDouble(sc.nextLine());
            return Double.isFinite(amount) ? amount : -1;
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}