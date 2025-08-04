package assignments;

import java.util.Scanner;

public class Rectangle {
	
	static void rectangleArea(double a, double b) {
		double area = a * b;
		System.out.println("Rectangle Area is:"+ area);
		
	}
	
	void rectanglePerimeter(double a, double b) {
		double perimeter = 2 * (a+b);
		System.out.println("Rectangle Perimeter is:"+perimeter);
	}

	public static void main(String[] args) {
		
		Rectangle s = new Rectangle();
		Scanner s1 = new Scanner(System.in);
		System.out.println("Enter length value of the rectangle:");
		double a = s1.nextDouble();
		System.out.println("Enter breadth value of the rectangle:");
		double b = s1.nextDouble();
		Rectangle.rectangleArea(a, b);
		s.rectanglePerimeter(a,b);
		s1.close();		

	}

}
