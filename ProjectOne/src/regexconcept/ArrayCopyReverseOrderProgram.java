package regexconcept;

import java.util.Arrays;

public class ArrayCopyReverseOrderProgram {

	public static void main(String[] args) {
		int[] rollnoA = new int[3];
		rollnoA[0] = 30;
		rollnoA[1] = 31;
		rollnoA[2] = 32;
		System.out.println(Arrays.toString(rollnoA));
		
		int[] rollnoB = new int[3];
//		rollnoB[0] = rollnoA[2];
//		rollnoB[1] = rollnoA[1];
//		rollnoB[2] = rollnoA[0];
		
		for(int i=0, j=2;i<rollnoA.length;i++,j--) {
			rollnoB[j]=rollnoA[i];
		}
		
		for(int i=0, j=rollnoB.length-1; i<rollnoA.length;i++, j--) {
			rollnoB[j]=rollnoA[i];
		}
		System.out.println(Arrays.toString(rollnoB));
		
	}

}

