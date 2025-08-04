package test_programs;

public class NestedForLoop1 {
    public static void main(String[] args) {
        int n = 5;
        for (int i = 0; i < n; i++) { // First level
            for (int j = 0; j < n; j++) { // Second level
                for (int k = 0; k < n; k++) { // Third level
                //    System.out.print("i=" + i + ", j=" + j + ", k=" + k);
                    System.out.print(" * ");
                }
                System.out.println();
            }

            System.out.println();
        }
    }
}
