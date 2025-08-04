package assignments;

class Demo{
	void watch(){
		System.out.println("Serials");
	}
}

class Demo1 extends Demo{
	//overriding Demo class watch()
	void watch() {
		System.out.println("Movies");		
	}
}
public class MethodOverriding {
	
	public static void main(String[] args) {
		Demo d = new Demo(); //parent class object
		d.watch();

		Demo1 d1 = new Demo1(); // Child class Object
		d1.watch();
		
		Demo d2 = new Demo1(); //  Upcasting
		d2.watch();
		
	}

}
