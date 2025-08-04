package practice;

abstract class Remote{
	abstract void buttons();
	abstract void cellButtons();
}


public class AbstractExamples extends Remote {

	@Override
	void buttons() {
		// TODO Auto-generated method stub
		System.out.println("This is TV remote buttons");
	}

	@Override
	void cellButtons() {
		// TODO Auto-generated method stub
		System.out.println("This is cellPhone buttons");
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		AbstractExamples a1 = new AbstractExamples();
		a1.buttons();
		a1.cellButtons();
	}

}
