package Assignment;


public class BankAccount {

    int accountNumber;
    double balance;
    String accountHolderName;

    public BankAccount(int accountNumber, double balance, String accountHolderName) {
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.accountHolderName = accountHolderName;
    }

    public void deposit(double amount) {
        balance += amount;
        System.out.println(accountHolderName + " Deposited: " + amount);
    }

    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println(accountHolderName + " Withdraw: " + amount);
        } else {
            System.out.println("Your withdraw amount is more than your balance");
        }
    }

    public void current_balance() {
        System.out.println(accountHolderName + " Current balance is: " + balance);
    }
}