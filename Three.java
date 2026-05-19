import java.util.*;

class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String msg) {
        super(msg);
    }
}
class NegativeAmountException extends Exception {
    public NegativeAmountException(String msg) {
        super(msg);
    }
}

public class Three {
    static double balance = 500;
    static void withdraw(double amount)
            throws InsufficientBalanceException, NegativeAmountException {

        if (amount < 0) {
            throw new NegativeAmountException(" Amount cannot be negative");
        }

        if (amount > balance) {
            throw new InsufficientBalanceException(" Insufficient balance");
        }

        balance -= amount;
        System.out.println("Withdrawal successful");
        System.out.println("Remaining Balance: " + balance);

    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter amount: ");
            double amt = sc.nextDouble();
            withdraw(amt);

        } catch (InputMismatchException e) {
            System.out.println("Invalid input! Enter numbers only.");

        } catch (NegativeAmountException e) {
            System.out.println(e.getMessage());

        } catch (InsufficientBalanceException e) {
            System.out.println(e.getMessage());

        } finally {
            System.out.println("Thank you for using ATM");
        }

        sc.close();
    }
}