package assignments;

import java.util.Scanner;

public class SquarePerimeter {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the side value:");
		double side = scanner.nextDouble();
		double perimeter = 4 * side;
		System.out.println("Square Perimeter:"+ perimeter);
		scanner.close();

	}

}
