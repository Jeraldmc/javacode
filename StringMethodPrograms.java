package assignments;

public class StringMethodPrograms {
	
	public static void main(String[] args) {
		
		String input = "Java is a OOPS language";
		
		//To Upper & Lower case
		System.out.println("To upper case:"+ input.toUpperCase());
		System.out.println("To lower case:"+ input.toLowerCase());
		
		//Concatenation
		System.out.println("Concatenated string:"+ input.concat(" and It is a Programming language"));
		
		//equals method and it's return type is boolean
		boolean b= input.equals("Java is a OOPS language");
		System.out.println("equals method"+ b);
		boolean b1= input.equals("JAVA is a OOPS language");
		System.out.println("equals methods"+b1);
		
		//equals ignore case
		boolean b3 = input.equalsIgnoreCase("JAVA is a OOPS language");
		System.out.println("equals ignore case:"+b3);
		
		String input1 = " -1Javalanguage1-  ";
		//trim function
		System.out.println("trim function:"+ input1.trim());
		
		//subString function
		System.out.println("substring:"+input.substring(6));
		System.out.println("subString:"+input.substring(3, 11));
		
		//contains method & its return type is boolean
		System.out.println("Contains"+input.contains("OOPS"));
		System.out.println("contains"+input.contains(input1));
		
		//replace method
		System.out.println("Replace:"+ input.replace('l', 'L'));
		
		//replace all
		System.out.println("ReplaceAll:"+input.replaceAll("[a,z]", "5"));
		System.out.println("ReplaceAll"+input.replaceAll("[a-z]", "5"));
		System.out.println("ReplaceAll"+input1.replaceAll("[0-9]", " "));
		
		//length method
		int size = input.length();		
		System.out.println("length of the string"+size);
	}

}
