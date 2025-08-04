package test_programs;
import java.util.Scanner;

public class pattern4 {
    // Encapsulate pattern logic for readability and reuse
    private static boolean shouldPrintStar(int i, int j) {
        return (i == 0 && j % 3 != 0) ||
                (i == 1) ||
                (i == 2) ||
                (i == 3 && j % 6 != 0) ||
                (i == 4 && j >= 2 && j <= 4) ||
                (i == 5 && j == 3);
    }


    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        // Taking number of rows and columns from user
        System.out.print("Enter number of rows (suggested: 6): ");
        int rows = scanner.nextInt();

        System.out.print("Enter number of columns (suggested: 7): ");
        int cols = scanner.nextInt();

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (shouldPrintStar(i, j)) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }

        scanner.close();
    }
}

