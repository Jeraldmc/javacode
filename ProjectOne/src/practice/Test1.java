package practice;

public class Test1 {
	
	void add () {
		
		int a =10 , b = 15, c = a+b;		
		System.out.println("addition is:" +" " + c);
	}
	
	static void printWord(){
		System.out.println("Hi this is Jerald");
	}
	
	Test1(){
		System.out.println("This is constructor");
	}
	
	
	public static void main(String[] args) {
		
	//	Test1 t1 = new Test1 ();
		new Test1();
		printWord();
	//	add();
		
		int e = 15;int g=20;
		int f = e%6;
		int h = e%g;
		System.out.println(f + " " + h);
		
	}

}
