package practice;
import java.util.Arrays;
import java.util.Scanner;

public class ArrayTableAssignments {

	public static void main(String[] args) {		
		
	/*	String name1 = "ram";
		String name2 ="sam";
		
	
		int[] rollno = new int[2];
		rollno[0] = 10;
		rollno[1] = 20;
		
		System.out.println("Name\tRollNo");
		System.out.println(name1+"\t"+rollno[0]);
		System.out.println(name2+"\t"+rollno[1]);
		System.out.println("-----------------");*/
		
		System.out.println("Enter name size:");
		Scanner scanner = new Scanner(System.in);
		int size=scanner.nextInt();
		String[] name = new String[size];
		System.out.println("Enter Rolls size:");
		int[] roll= new int[scanner.nextInt()];
			
		System.out.println("Enter names:");			
		for(int i=0;i<name.length;i++) {
		name[i] = scanner.next();		
		}	
	
		System.out.println("Enter rollnumbers:");	
		for(int i=0;i<roll.length;i++) {
			roll[i]=scanner.nextInt();
		}
		System.out.println("\n\n");
		System.out.println("Name\t|\tRollNo\n-------------------------");
		for(int i=0;i<size;i++) {
			System.out.println(name[i]+"\t|\t"+roll[i]);
		}
		System.out.println("\n\n");
		System.out.print("Name\t|\t");
		for(int i=0;i<size;i++) {
			System.out.print(name[i]+"\t|\t");
		}
		System.out.println();
		
		// Dynamic horizontal line
		int columnWidth = 8;
		int totalWidth = (size + 5) * columnWidth;
		for (int i = 0; i < totalWidth; i++) {
		    System.out.print("-");
		}
	//System.out.println();
		
		System.out.print("\nRollNo\t|\t");
		for(int i=0;i<size;i++) {
			System.out.print(roll[i]+"\t|\t");
		}
		
		System.out.println("\n\n");
		System.out.println("Name\nRollNo\n-------------------------");
		for(int i=0;i<size;i++) {
			System.out.println(name[i]+"\t\n"+roll[i]);
		}
		
		System.out.println("\n\n");
	//	System.out.println("Name\t|\tRollNo\n-------------------------");
		for(int i=0;i<size;i++) {
			System.out.println("My name is "+name[i]+" and Roll No is "+roll[i]);
		}
		scanner.close();
	}
}


