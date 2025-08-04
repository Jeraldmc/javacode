package practice;

abstract class Abstract3{
	abstract void add();
	
	void sub() {
		System.out.println("This is concrete method of Abstract class");
	}
	
	public static void action() {
		System.out.println("Jerald");
	}
}

public class Abstract1 extends Abstract3{

	@Override
	void add() {
		// TODO Auto-generated method stub
		System.out.println("This is overridden method of Abstratc class Program1");
	} 
	
	public static void main(String[] args) {
		Abstract1 ob1 = new Abstract1();
		ob1.add();
		ob1.sub();
		Abstract3.action();
			}

}


