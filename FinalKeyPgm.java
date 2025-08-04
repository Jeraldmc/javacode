package practice;

public class FinalKeyPgm  {
	
	final int speed = 100;
	
	 void car(int speed) {
	//	this.speed = speed;
		 System.out.println(this.speed);
		 System.out.println(speed);
		
	}
	
public static void main(String[] args) {
	FinalKeyPgm f = new FinalKeyPgm();
	f.car(50);
}
		
}	

