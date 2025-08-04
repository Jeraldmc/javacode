package practice;

class Ab{
	int num = 50;	
	void add() {
		int a = 10;
		int b = 20;
		int c = a +b;
		System.out.println("Addition:"+ c);
	}
	
	}

class B extends Ab{
	int val = 100;
		void add() {
		int a = 30;
		int b =40;
		int c = a +b;
		System.out.println("Addition:"+ c);
	}
}

public class Inheritance1{
	
	public static void main(String[] args) {
		Ab a= new Ab(); // Super class
		System.out.println(a.num);
		a.add();		
		B b1 = new B(); // Child Class
		System.out.println(b1.num);
		System.out.println(b1.val);
		b1.add();
		
	}

}
