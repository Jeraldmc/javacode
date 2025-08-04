package assignments;

import java.util.Scanner;

public class Square {
	
	static void squareArea(double a) {
		double area = a * a;
		System.out.println("Area of the Square:"+ area);
		
	}
	
	void perimeter(double a) {
		double perimeter = 4 * a;
		System.out.println("Perimeter of the square:"+perimeter);
	}

	public static void main(String[] args) {
		
		Square s = new Square();
		Scanner s1 = new Scanner(System.in);
		System.out.println("Enter side value of the square:");
		double a = s1.nextDouble();
		Square.squareArea(a);
		s.perimeter(a);
		s1.close();		

	}

}
