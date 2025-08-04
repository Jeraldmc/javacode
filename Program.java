package practice;

class Sample implements Alpha
{

	@Override
	public void disp() {
		// TODO Auto-generated method stub
		System.out.println("abstract method 1 in interface ");
	}

	@Override
	public void test() {
		// TODO Auto-generated method stub
		System.out.println("abstract method 2 in interface ");
	}
	
}

public class Program {
	
		public static void main(String[] args) {
			Alpha ref;
			ref = new Sample();
			ref.disp();
			ref.test();
			System.out.println(Alpha.d);
			System.out.println(Alpha.x);
			
		}
	

}
