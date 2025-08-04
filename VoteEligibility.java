package assignments;

public class VoteEligibility {
	
    public static void main(String[] args) {
        
        int age = 70;

        if (age >= 18) {
            System.out.println("You are eligible to vote.");

            if (age >= 60) {
                System.out.println("You are senior citizen and you can vote");
            } else {
                System.out.println("You are not senior citizen and you can vote");
            }

        } else {
            System.out.println("You are not eligible to vote.");
        }

        System.out.println("Program completed.");
    }

}
