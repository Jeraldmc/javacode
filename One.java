package practice;

abstract class Program1{
	abstract void add();
	void sub() {
		System.out.println("Concrete Method");
}
}
public class One extends Program1{		

	@Override
	void add() {
		// TODO Auto-generated method stub
		System.out.println("This is overridden of add method of abstract class");
	}
	
	public static void main(String[] args) {
		One a = new One();
		a. add();
		a. sub();	}
	

}
