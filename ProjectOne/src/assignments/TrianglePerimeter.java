package assignments;

import java.util.Scanner;

public class TrianglePerimeter {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter length value of the rectangle:");
		double a = scanner.nextDouble();
		System.out.println("Enter breadth value of the rectangle:");
		double b = scanner.nextDouble();
		System.out.println("Enter height value of the Triangle:");
		double c= scanner.nextDouble();
		double perimeter = a + b + c;
		System.out.println("Triangle Perimeter:"+ perimeter);
		scanner.close();

	}

}
