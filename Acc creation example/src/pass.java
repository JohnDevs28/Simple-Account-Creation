import java.util.Scanner;

public class pass {
    public pass() {
    }

    public void password() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the password: ");

        String pass1;
        for(pass1 = scanner.nextLine(); pass1.isEmpty(); pass1 = scanner.nextLine()) {
            System.out.print("Enter the password: ");
        }

        while(pass1.length() < 8 || pass1.length() > 16) {
            System.out.println("The minimum character is between 8-16");
            System.out.print("Enter the password: ");
            pass1 = scanner.nextLine();
        }

        while(pass1.contains(" ")) {
            System.out.println("Your password must not contain spaces");
            System.out.print("Enter the password: ");
            pass1 = scanner.nextLine();
        }

        System.out.print("Your password is " + pass1 + " please confirm it by saying accept/retry: ");

        String confirm;
        for(confirm = scanner.nextLine(); !confirm.equalsIgnoreCase("retry") && !confirm.equalsIgnoreCase("accept"); confirm = scanner.nextLine()) {
            System.out.print("Please enter a valid input: ");
        }

        while(confirm.equalsIgnoreCase("retry")) {
            System.out.print("Enter the password: ");

            for(pass1 = scanner.nextLine(); pass1.length() < 8 || pass1.length() > 16; pass1 = scanner.nextLine()) {
                System.out.println("The minimum character is between 8-16");
                System.out.print("Enter the password: ");
            }

            while(pass1.contains(" ")) {
                System.out.println("Your password must not contain spaces");
                System.out.print("Enter the password: ");
                pass1 = scanner.nextLine();
            }

            System.out.print("Your password is " + pass1 + " please confirm it by saying accept/retry: ");
            confirm = scanner.nextLine();
        }

        while(!confirm.equalsIgnoreCase("retry") && !confirm.equalsIgnoreCase("accept")) {
            System.out.print("Please enter a valid input: ");
            confirm = scanner.nextLine();
        }

        System.out.print("You confirmed " + pass1 + " as your password");
        scanner.close();
    }
}