package assignments;

public class NestedIfElseBlock {
	
    public static void main(String[] args) {
        
        int number = 70;

        if (number >= 18) {
            System.out.println("India");

            if (number >= 60) {
                System.out.println("Chennai");
            } else {
                System.out.println("Bangalore");
            }

        } else {
            System.out.println("Delhi");
        }

        System.out.println("Program completed.");
    }

}
