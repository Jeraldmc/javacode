package test_programs;

import java.util.Arrays;
import java.util.Scanner;

public class ArrayPrograms {

	public static void main(String[] args) {
		  Scanner s1 = new Scanner(System.in);		
	      System.out.println("Enter Array Size:");
	      int[] a = new int[s1.nextInt()]; 
	      System.out.println("Size of array a: " + a.length);    
       
        
		System.out.println("Enter Array Values:");
		for(int i=0;i<a.length;i++) {
			a[i]=s1.nextInt();
		}		
		System.out.println("Array values are:"+Arrays.toString(a));
		
		
 //	Copying Array A to Array B
		// assign same size to b
        int[] b = new int[a.length];
        System.out.println("Size of array b: " + b.length);
        
		for(int i=0;i<a.length;i++) {
			b[i]= a[i];
		}
		
		System.out.println("Copy of the A to B"+Arrays.toString(b));	
		s1.close();
		boolean b1 = Arrays.equals(a, b);
		System.out.println("A&B are equal:"+b1);

	}

}
