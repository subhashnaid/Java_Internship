import java.util.Scanner;

public class PasswordChecker {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your password: ");
        String password = sc.nextLine();

        int score = 0;

        // Check password length
        if (password.length() >= 8) score++;
        else System.out.println(" Password should be at least 8 characters.");

        // Check for uppercase
        if (password.matches(".*[A-Z].*")) score++;
        else System.out.println(" Add at least one uppercase letter.");

        // Check for lowercase
        if (password.matches(".*[a-z].*")) score++;
        else System.out.println(" Add at least one lowercase letter.");

        // Check for digit
        if (password.matches(".*[0-9].*")) score++;
        else System.out.println(" Add at least one number.");

        // Check for special character
        if (password.matches(".*[!@#$%^&*()_+\\-=\\[\\]{};':\"\\\\|,.<>/?].*")) score++;
        else System.out.println("Add at least one special character.");

        // Final strength assessment
        System.out.print(" Password Strength: ");
        switch (score) {
            case 5 -> System.out.println("Strong ");
            case 3, 4 -> System.out.println("Medium ");
            default -> System.out.println("Weak ");
        }

        sc.close();
    }
}
