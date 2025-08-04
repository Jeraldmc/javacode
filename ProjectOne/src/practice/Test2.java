package practice;

public class Test2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a =2 ;
		for(int i=1;i<=10;i++) {
			System.out.println("Tables:"+a+"*"+i+"="+a*i);
		}
		
		int b=10, c=5;
		System.out.println("b:"+ b+" "+"c:"+c);
		b=b+c;
		c=b-c;
		b=b-c;
		System.out.println("b:"+ b+" "+"c:"+c);
		
		int d = 15;
		int e = 4;
		int f = d-((d/e)*e);
		System.out.println("Reminder:"+f);
		
		String s = "School";
		System.out.println(s.repeat(10));

	}

}
