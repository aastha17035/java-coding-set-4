import java.util.*;

class InvalidNameException extends Exception {
    public InvalidNameException(String msg) {
        super(msg);
    }
}

class InvalidAgeException extends Exception {
    public InvalidAgeException(String msg) {
        super(msg);
    }
}

class InvalidEmailException extends Exception {
    public InvalidEmailException(String msg) {
        super(msg);
    }
}

public class Four {

    static void validate(String name, int age, String email)
            throws InvalidNameException, InvalidAgeException, InvalidEmailException {

        if (name == null || name.trim().isEmpty()) {
            throw new InvalidNameException(" Name cannot be empty");
        }

        if (age < 18) {
            throw new InvalidAgeException("Age must be 18 or above");
        }

        if (!email.contains("@")) {
            throw new InvalidEmailException("Email must contain '@'");
        }

        System.out.println(" Registration Successful!");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Age: ");
            int age = sc.nextInt();
            sc.nextLine(); // clear buffer

            System.out.print("Enter Email: ");
            String email = sc.nextLine();

            validate(name, age, email);

        } catch (InvalidNameException e) {
            System.out.println(e.getMessage());

        } catch (InvalidAgeException e) {
            System.out.println(e.getMessage());

        } catch (InvalidEmailException e) {
            System.out.println(e.getMessage());

        } catch (InputMismatchException e) {
            System.out.println("Invalid input! Age must be a number.");

        } finally {
            System.out.println("Form processing completed.");
        }

        sc.close();
    }
}