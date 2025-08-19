package credentialgenarator;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("=== SKIT Credentials Generator ===");
            System.out.print("Enter First Name: ");
            String firstName = sc.nextLine();

            System.out.print("Enter Last Name: ");
            String lastName = sc.nextLine();

            System.out.println("\nPlease choose the department:");
            System.out.println("1. Technical");
            System.out.println("2. Admin");
            System.out.println("3. Human Resource");
            System.out.println("4. Legal");

            Department chosen = null;
            while (chosen == null) {
                System.out.print("Enter choice (1-4): ");
                try {
                    int choice = Integer.parseInt(sc.nextLine().trim());
                    chosen = Department.fromChoice(choice);
                    if (chosen == null) {
                        System.out.println("Invalid choice. Please enter 1, 2, 3, or 4.");
                    }
                } catch (NumberFormatException | InputMismatchException ex) {
                    System.out.println("Invalid input. Please enter a number 1-4.");
                }
            }

            Employee emp = new Employee(firstName, lastName);
            CredentialService service = new CredentialService();

            String email = service.generateEmailAddress(emp, chosen);
            String password = service.generatePassword(12); // length can be adjusted

            emp.setEmail(email);
            emp.setPassword(password);

            System.out.println();
            service.showCredentials(emp);
        }
    }
}
