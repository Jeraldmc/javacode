package assignments;

public class StringReverseForLoop {
	public static void main(String[] args) {
		String input = "I am Jerald";
		String reverse = "";
		
		for(int i = input.length()-1; i>=0; i--) {
			char c = input.charAt(i);
			System.out.println(c);
			reverse = reverse+c;
		}
	
		System.out.println(reverse);
	}

}
