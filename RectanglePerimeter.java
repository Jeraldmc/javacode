package assignments;

import java.util.Scanner;

public class RectanglePerimeter {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter length value of the rectangle:");
		double a = scanner.nextDouble();
		System.out.println("Enter breadth value of the rectangle:");
		double b = scanner.nextDouble();
		double perimeter = 2 * (a+b);
		System.out.println("Rectangle Perimeter is:"+perimeter);
		scanner.close();

	}

}
