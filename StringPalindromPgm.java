package assignments;

public class StringPalindromPgm {
	public static void main(String[] args) {
		String input = "LIRIL";
		String reverse = "";
		for(int i=input.length()-1;i>=0;i--) {
			char c = input.charAt(i);
			System.out.println(c);
			reverse=reverse+c;
		}
		System.out.println(reverse);
		if(input.equals(reverse)) {
			System.out.println("The given string is palindrome");
		}
		else
		{
			System.out.println("The given string is not palindrome");
		}
	}

}
