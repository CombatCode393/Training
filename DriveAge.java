import java.util.Scanner;

public class DriveAge {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double age;
        String menu;
        do {
            System.out.println("Enter ur age");
            age = scanner.nextDouble();
            while (age <= 0) {
                System.out.println("Invalid input, enter a valid age");
                age = scanner.nextInt();
            }
            if (age >= 15.5 && age <= 15.99) {
                System.out.println("You can drive with a parent!");
            } else if (age >= 16) {
                System.out.println("You can drive without!");
            } else {
                System.out.println("You cant drive");
            }
            System.out.println("Enter e to exit or r to re-run");
            menu = scanner.next();
            while (!menu.equals("r") && !menu.equals("R") && !menu.equals("E") && !menu.equals("e")) {
                System.out.println("Invalid intpu, enter e or r");
                menu = scanner.next();
            }
            if (menu.equals("E") || menu.equals("e")) {
                System.out.println("Program ending...");
            }
        } while (menu.equals("r") || menu.equals("R"));
    }
}