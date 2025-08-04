package regexconcept;

import java.util.Arrays;

public class ArrayEqualsProgram {

	public static void main(String[] args) {
		int[] rollnoA = new int[3];
		rollnoA[0] = 30;
		rollnoA[1] = 31;
		rollnoA[2] = 32;
		System.out.println(Arrays.toString(rollnoA));
		
		int[] rollnoB = new int[3];
		rollnoB[0] = 30;
		rollnoB[1] = 31;
		rollnoB[2] = 32;
		System.out.println(Arrays.toString(rollnoB));
		
		boolean b = Arrays.equals(rollnoA, rollnoB);
		if(b == true) {
			System.out.println("Given arrays are same");
		}
		else {
		System.out.println("Not equal");
	}

}}

