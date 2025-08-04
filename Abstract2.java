package practice;

public class Abstract2 extends Abstract3{

	@Override
	void add() {
		// TODO Auto-generated method stub
		System.out.println("This is overridden method of Abstratc class Program1");
	}
	
	public static void main(String[] args) {
		Abstract2 ob1 = new Abstract2();
		ob1.add();
		ob1.sub();

	}

}
