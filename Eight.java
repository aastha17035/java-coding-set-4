import java.util.*;

// Custom Exception
class AccountLockedException extends Exception {
    public AccountLockedException(String msg) {
        super(msg);
    }
}

public class Eight {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String correctPassword = "1234";

        int attempts = 0;

        while (attempts < 3) {
            try {
                System.out.print("Enter Password: ");
                String input = sc.nextLine();

                if (!input.equals(correctPassword)) {
                    throw new Exception("Wrong Password!");
                }

                System.out.println("Login Successful!");
                break;

            } catch (Exception e) {
                System.out.println(e.getMessage());
                attempts++;

            }
        }

        // After 3 failed attempts
        if (attempts == 3) {
            try {
                throw new AccountLockedException("Account Locked after 3 attempts!");
            } catch (AccountLockedException e) {
                System.out.println(e.getMessage());
            }
        }
        sc.close();
    }
}