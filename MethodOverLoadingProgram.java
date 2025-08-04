package assignments;

public class MethodOverLoadingProgram {
	
	    // Method 1: add two integers
	    public void add(int a, int b) {
	    	int c = a + b;
	    	System.out.println("Sum of two integers: "+ c);
	     
	    }

	    // Method 2: add three integers
	    public int add(int a, int b, int c) {
	        return a + b + c;
	    }

	    // Method 3: add two double values
	    public double add(double a, double b) {
	        return a + b;
	    }

	    // Method 4: add a string and an integer (returns a string)
	    public String add(String s, int a) {
	        return s + a;
	    }

	    public static void main(String[] args) {
	        MethodOverLoadingProgram obj = new MethodOverLoadingProgram();

	     //   System.out.println("Sum of two integers: " + obj.add(10, 20));              // Calls method 1
	        obj.add(10, 20); 
	        System.out.println("Sum of three integers: " + obj.add(5, 15, 25));         // Calls method 2
	        System.out.println("Sum of two doubles: " + obj.add(12.5, 7.3));            // Calls method 3
	        System.out.println("String and integer: " + obj.add("Total is: ", 100));    // Calls method 4
	    }
	

}
