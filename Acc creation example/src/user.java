import java.util.Scanner;

public class user {
    public user() {
    }

    public void username() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the Username: ");

        String user1;
        for(user1 = scanner.nextLine(); user1.isEmpty(); user1 = scanner.nextLine()) {
            System.out.print("Enter the Username: ");
        }

        while(user1.length() < 4 || user1.length() > 16) {
            System.out.println("The minimum character is between 4-16");
            System.out.print("Enter the Username: ");
            user1 = scanner.nextLine();
        }

        while(user1.contains(" ")) {
            System.out.println("Your Username must not contain spaces");
            System.out.print("Enter the Username: ");
            user1 = scanner.nextLine();
        }

        System.out.print("Your Username is " + user1 + " please confirm it by saying accept/retry: ");

        String confirm;
        for(confirm = scanner.nextLine(); !confirm.equalsIgnoreCase("retry") && !confirm.equalsIgnoreCase("accept"); confirm = scanner.nextLine()) {
            System.out.print("Please enter a valid input: ");
        }

        while(confirm.equalsIgnoreCase("retry")) {
            System.out.print("Enter the password: ");

            for(user1 = scanner.nextLine(); user1.length() < 4 || user1.length() > 16; user1 = scanner.nextLine()) {
                System.out.println("The minimum character is between 4-16");
                System.out.print("Enter the Username: ");
            }

            while(user1.contains(" ")) {
                System.out.println("Your Username must not contain spaces");
                System.out.print("Enter the Username: ");
                user1 = scanner.nextLine();
            }

            System.out.print("Your Username is " + user1 + " please confirm it by saying accept/retry: ");
            confirm = scanner.nextLine();
        }

        while(!confirm.equalsIgnoreCase("retry") && !confirm.equalsIgnoreCase("accept")) {
            System.out.print("Please enter a valid input: ");
            confirm = scanner.nextLine();
        }

        System.out.println("You confirmed " + user1 + " as your Username");
        pass passObject = new pass();
        passObject.password();
        scanner.close();
    }
}
