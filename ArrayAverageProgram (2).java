package regexconcept;

import java.util.Arrays;

public class ArrayAverageProgram {

	public static void main(String[] args) {
		int[] rollnoA = new int[4];
		int sum = 0;
		double avg;
		rollnoA[0] = 300;
		rollnoA[1] = 139;
		rollnoA[2] = 237;
		rollnoA[3] = 15;
		System.out.println(Arrays.toString(rollnoA));
		
		
		for(int i=0;i<rollnoA.length;i++) {
		
			sum  = sum+ rollnoA[i];
		}
		System.out.println("Sum of given array number:"+ sum);
		
		avg = (double) sum / rollnoA.length;
		
		System.out.println("Avarage of Given Array Values:"+ avg);
	}
}
	//	int temp = rollnoA[0];
//	int	avg = temp + rollnoA[1];
//	int	avg1 = avg+rollnoA[2];
//	int avg2= avg1/rollnoA.length;	
//		System.out.println(avg2);
//		
//		while(rollnoA[temp]>0) {
//		
//			int avg = (rollnoA[0]+rollnoA[1]+rollnoA[2]) / rollnoA.length;
//	
//	}
//	
//}

