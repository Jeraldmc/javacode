package regexconcept;

import java.util.Arrays;
import java.util.Scanner;

public class ArrayCopyProgram {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the size of the array:");
		int[] rollnoA = new int[scanner.nextInt()];
		int[] rollnoB = new int[rollnoA.length];
		System.out.println(" the copied array's size:"+rollnoB.length);
		
		System.out.println("Enter the values of array:");
		for(int i =0, j=0; i<rollnoA.length;i++,j++) {
		 rollnoA[i]=scanner.nextInt();
		 rollnoB[j]=rollnoA[i];
		}
		System.out.println("rollnoA value:"+ Arrays.toString(rollnoA));
		System.out.println("rollnoB is copied from rollnoA:"+ Arrays.toString(rollnoB));
		scanner.close();		
	}
	
}


