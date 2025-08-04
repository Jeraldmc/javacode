package assignments;
import java.util.Scanner;

public class CircleAreaAndCircumference {
	
	static void circleArea(double a, double b) {
		double area = b * a *a;
		System.out.println("Area of a circle is:" +area);
		
	}
	
	void circleCircumference(double a, double b){
		double circumference = 2 * b * a;
		System.out.println("Circumference of a circle is:" + circumference);
		
	}

	public static void main(String[] args)  {
		
		CircleAreaAndCircumference d = new CircleAreaAndCircumference();		
		Scanner s1 = new Scanner(System.in);
		System.out.println("Enter your PI value:");
		double pi = s1.nextDouble();
		System.out.println("Enter your radius value:");
		double radius = s1.nextDouble();
		
		
		circleArea(radius, pi);
		d.circleCircumference(radius,pi);
		
		s1.close();
		

	}

}
