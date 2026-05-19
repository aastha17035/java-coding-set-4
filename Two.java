class BankAccount {
    private double balance = 10000; 
    protected String accountHolder = "Aastha"; 
    public double checkBalance() {
        return balance;
    }
    void withdraw(double amount) {
        if (amount > balance) {
            System.out.println("Insufficient balance!");
        } else {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        }
    }
}
class PremiumAccount extends BankAccount {

    public void showDetails() {
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Balance: " + checkBalance());
    }
}

public class Two {
        public static void main(String[] args) {
         BankAccount user = new BankAccount();

        // Public access → allowed
        System.out.println("Balance: " + user.checkBalance());
        user.withdraw(2000);
        PremiumAccount premium = new PremiumAccount();
        premium.showDetails();
    }
}