package test_programs;
import java.util.Scanner;
public class paatern5 {


   public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input size
        System.out.print("Enter size (recommended: 6 or more): ");
        int n = scanner.nextInt();

        // Top half of heart (2 semicircles)
        for (int i = 0; i < n; i++) {
            for (int j = 0; j <= 4 * n; j++) {
                double d1 = Math.sqrt(Math.pow(i - n, 2) + Math.pow(j - n, 2));
                double d2 = Math.sqrt(Math.pow(i - n, 2) + Math.pow(j - 3 * n, 2));

                if (d1 < n + 0.5 || d2 < n + 0.5) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }

        // Bottom half (inverted triangle)
        for (int i = 1; i < 2 * n; i++) {
            for (int j = 0; j < i; j++)
                System.out.print(" ");
            for (int j = 0; j < 4 * n + 1 - 2 * i; j++)
                System.out.print("*");
            System.out.println();
        }

        scanner.close();
    }
}

