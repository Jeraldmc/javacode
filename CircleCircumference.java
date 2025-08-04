package assignments;
import java.util.Scanner;

public class CircleCircumference {
	
	static double pi = Math.PI;

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the radius value:");
		double radius = scanner.nextDouble();
		double circumference = 2 * pi * radius;
		System.out.println("Area Circumference value:" + circumference);
		scanner.close();
	}

}
