package assignments;

import java.util.Scanner;

public class Triangle {
	
	static void triangleArea(double base, double height) {
		double area = 0.5 * base * height;
		System.out.println("Triangle Area is:"+ area);
		
	}
	
	void trianglePerimeter(double a, double b, double c) {
		double perimeter = a+b+c;
		System.out.println("Triangle Perimeter is:"+perimeter);
	}

	public static void main(String[] args) {
		
		Triangle s = new Triangle();
		Scanner s1 = new Scanner(System.in);
		System.out.println("Enter base value of the Triangle:");
		double a = s1.nextDouble();
		System.out.println("Enter height value of the Triangle:");
		double b = s1.nextDouble();
		System.out.println("Enter length value of the Triangle:");
		double c = s1.nextDouble();
		Triangle.triangleArea(a, b);
		s.trianglePerimeter(a,b,c);
		s1.close();		

	}

}
