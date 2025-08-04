package assignments;

import java.util.Arrays;
import java.util.Scanner;

public class ArrayReverse {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the size of the array:");
		int[] input = new int[scanner.nextInt()];
		int[] reverse = new int[input.length];
		System.out.println(" the copied array's size:"+reverse.length);
		
		System.out.println("Enter the values of array:");
		for(int i =0; i<input.length;i++) {
		 input[i]=scanner.nextInt();
		 }
		System.out.println("Input Array value:"+ Arrays.toString(input));
		
		for(int i=0, j=reverse.length-1;i<input.length;i++,j--) {
			reverse[j]=input[i];
		}
		
		System.out.println("Reverse Array is copied from rollnoA:"+ Arrays.toString(reverse));
		scanner.close();		
	}
	
}


