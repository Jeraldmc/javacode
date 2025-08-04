package assignments;

public class CallStaticMethod {
	
	static void add(int a, int b) {
		int c = a + b;
		System.out.println(c);
	}
	
	static void subtract() {
		int a = 100;
		int b = 50;
		int c = a -b;
		System.out.println(c);
	}
	
	static void printYourName(String s) {
		System.out.println(s);
	}

	public static void main(String[] args) {			
		add(50,100);
		subtract();
		printYourName("Jerald");
	}

}
