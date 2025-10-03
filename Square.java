import java.util.Scanner;

public class Square {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int square;
        String chara;
        System.out.println("Enter the dimensions of ur square");
        square = scanner.nextInt();
        System.out.println("Enter the character");
        chara = scanner.next();
        for (int i = 0; i < square; i++) {
            for (int j = 0; j < square; j++) {
                if (i == 0 || i == square - 1 || j == 0 || j == square - 1) {
                    System.out.println(chara + " ");
                } else {
                    System.out.println(" ");
                }
            }
            System.out.println();
        }
    }
}
