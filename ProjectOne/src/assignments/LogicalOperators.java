package assignments;

public class LogicalOperators {
	
	 public static void main(String[] args) {
	        
	        int a = 10;
	        int b = 10;

	        if (a > 5 && b > 5) {
	            System.out.println("a > 5 && b > 5 is TRUE");
	        } else {
	            System.out.println("a > 5 && b > 5 is FALSE");
	        }
	        
	        if (a > 5 || b < 5) {
	            System.out.println("a > 5 || b < 5 is TRUE");
	        } else {
	            System.out.println("a > 5 || b < 5 is FALSE");
	        }
	        
	        if (!(a == b)) {
	            System.out.println("!(a == b) is TRUE");
	        } else {
	            System.out.println("!(a == b) is FALSE");
	        }
	       
	        if (!(a > 5 || b > 5)) {
	            System.out.println("!(a > 5 || b > 5) is TRUE");
	        } else {
	            System.out.println("!(a > 5 || b > 5) is FALSE");
	        }
	    }

}
