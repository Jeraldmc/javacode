package practice;

class A1{
	
	void disp1() {
		System.out.println("Class A1's disp method");
	}
}

class A2  extends A1 implements Interface1, Interface2 {
	
	
	@Override
	public void show() {
		// TODO Auto-generated method stub
		System.out.println("Interface1's show method");
	}

	@Override
	public void disp() {
		// TODO Auto-generated method stub
		System.out.println("Interface2's disp method");
	}

	@Override
	public void display() {
		// TODO Auto-generated method stub
		System.out.println("Interface1's display method");
	}
	
}

public class A {
	
	public static void main(String[] args) {
		Interface1 ref1; 
		ref1 = new A2();
		
		Interface2 ref2;
		ref2 = new A2();
		
		A1 a1= new A2();
		ref2.disp();
		a1.disp1();
		ref1.display();
		ref1.show();
		System.out.println(Interface1.s);
		System.out.println(Interface2.s1);
	}

}
