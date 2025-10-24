import java.util.*;

class Account {
    private String accountNumber, holderName;
    private double balance;

    public Account(String accountNumber, String holderName) {
        this.accountNumber = accountNumber; this.holderName = holderName; this.balance = 0;
    }
    public void deposit(double amount) { balance += amount; }
    public boolean withdraw(double amount) {
        if (amount > balance) return false;
        balance -= amount; return true;
    }
    public String toString() {
        return accountNumber + ": " + holderName + ", Balance: " + balance;
    }
}

class Bank {
    private List<Account> accounts = new ArrayList<>();

    public void addAccount(Account a) { accounts.add(a); }
    public boolean removeAccount(String accountNumber) {
        return accounts.removeIf(a -> a.toString().startsWith(accountNumber));
    }
    public boolean deposit(String accountNumber, double amount) {
        for (Account a : accounts) {
            if (a.toString().startsWith(accountNumber)) {
                a.deposit(amount); return true;
            }
        }
        return false;
    }
    public boolean withdraw(String accountNumber, double amount) {
        for (Account a : accounts) {
            if (a.toString().startsWith(accountNumber)) {
                return a.withdraw(amount);
            }
        }
        return false;
    }
    public void printAccounts() {
        for (Account a : accounts) System.out.println(a);
    }
}

public class BankAccountExample {
    public static void main(String[] args) {
        Bank bank = new Bank();
        Account a1 = new Account("001", "Tom");
        Account a2 = new Account("002", "Jerry");
        bank.addAccount(a1);
        bank.addAccount(a2);
        bank.deposit("001", 1000);
        bank.withdraw("002", 100); // should fail
        bank.printAccounts();
    }
}