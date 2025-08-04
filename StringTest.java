package encapsulationconcept;

public class StringTest {
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s1 = "Jerry"; // String Pool Memory
		String s2 = "Jerry";
		
	boolean b1 = s1.equals(s2);
	System.out.println(b1);
	if (s1 == s2) {
		System.out.println("Equal");
	}
	else
		System.out.println("Not Equal");
	
	
		String a1 = new String("Jerry"); // Heap Memory
			boolean b2 = s1.equals(a1);
			System.out.println(b2);
			if (s1 == a1) {
				System.out.println("Equal");
			}
			else
				System.out.println("Not Equal");
		
	}

}
