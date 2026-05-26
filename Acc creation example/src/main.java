import java.util.Scanner;

final class main {
    main() {
    }

    void main() {
        Scanner scanner = new Scanner(System.in);

        for(String detect = scanner.nextLine(); !detect.equalsIgnoreCase("create"); detect = scanner.nextLine()) {
            IO.println("Input only accepts \"Create\"");
        }

        user userObject = new user();
        userObject.username();
        scanner.close();
    }
}
