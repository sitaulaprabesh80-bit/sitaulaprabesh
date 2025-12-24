package Assignment;


public class Main {
    public static void main(String[] args) {

        BankAccount Bank1 = new BankAccount(98709545, 1000000.0, "sher bahadur deuba");
        BankAccount Bank2 = new BankAccount(565438500, 200000.0, "kp oli");

        Bank1.deposit(6000);
        Bank1.withdraw(3000);
        Bank1.current_balance();

        Bank2.deposit(450000);
        Bank2.withdraw(50000);
        Bank2.current_balance();
    }
}