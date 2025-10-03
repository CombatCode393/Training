import java.util.Scanner;

public class Students {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String menu;
        int students;
        double avrgrades;
        avrgrades = 0;
        do {
            System.out.println("Enter how many students in the grade");
            students = scanner.nextInt();
            double studentgrades[] = new double[students];
            String studentnames[] = new String[students];
            for (int i = 0; i < students; i++) {
                System.out.println("Enter the students name");
                studentnames[i] = scanner.next();
                System.out.println("Enter the students grade");
                studentgrades[i] = scanner.nextDouble();
                avrgrades += studentgrades[i];
            }
            System.out.println("The grade average is " + (avrgrades / students));
            System.out.println("Enter r to re-run or e to exit");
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
