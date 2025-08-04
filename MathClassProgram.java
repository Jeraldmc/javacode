package assignments;
//import java.lang.Math;

public class MathClassProgram {
	static int num1 = 5;
	static int num2 = 10;
	static long n1 = 12346995222355l;
	static long n2 = 12346995222356l;
	static double number1 = 25.0;
    static double number2 = 4.0;
    static double negativeNumber = -15.5;

	public static void main(String[] args) {
		
		System.out.println(Math.PI);		        

		        // Square root
		        System.out.println("Square root of " + number1 + " is: " + Math.sqrt(number1));

		        // Power
		        System.out.println(number1 + " raised to the power of " + number2 + " is: " + Math.pow(number1, number2));

		        // Absolute value
		        System.out.println("Absolute value of " + negativeNumber + " is: " + Math.abs(negativeNumber));

		        // Maximum and Minimum
		        System.out.println("Maximum of " + number1 + " and " + number2 + " is: " + Math.max(number1, number2));
		        System.out.println("Minimum of " + number1 + " and " + number2 + " is: " + Math.min(number1, number2));

		        // Trigonometric functions (values are in radians)
		        double radians = Math.toRadians(30); // converting 30 degrees to radians
		        System.out.println("Sin(30 degrees): " + Math.sin(radians));
		        System.out.println("Cos(30 degrees): " + Math.cos(radians));
		        System.out.println("Tan(30 degrees): " + Math.tan(radians));

		        // Rounding
		        double value = 5.67;
		        System.out.println("Ceiling of " + value + " is: " + Math.ceil(value));
		        System.out.println("Floor of " + value + " is: " + Math.floor(value));
		        System.out.println("Round of " + value + " is: " + Math.round(value));

		        // Random number between 0.0 and 1.0
		        System.out.println("Random number: " + Math.random());
		        
		     // Addition of numbers
		        System.out.println("Addition of int: " + Math.addExact(num1, num2));
		        System.out.println("Additionof long: " + Math.addExact(n1, n2));
		        
		     //Subtract of numbers
		        System.out.println("Subtraction: " + Math.subtractExact(num1, num2)); 
		        
		     // Multiplication of numbers
		         System.out.println("Multiplication: " + Math.multiplyExact(num1, num2)); 
		     //Division of number
		         System.out.println("Division:"+Math.divideExact(num2, num1));
	}

}
