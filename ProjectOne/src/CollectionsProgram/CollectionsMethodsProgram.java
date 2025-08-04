package CollectionsProgram;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class CollectionsMethodsProgram {

	public static void main(String[] args) {
	//This is the way of getting values in arraylist
		ArrayList<Integer> a1 = new ArrayList<Integer>();
		a1.add(100);
		a1.add(200);
		a1.add(400);
		a1.add(300);
		Collections.sort(a1);
		System.out.println(a1);
		
		//This is another way of getting values in arraylist - new ArrayList<>(Arrays.asList(10,20,30,10,10, 10, 100, 15,40,35,20));	
		Collection<Integer> numbers = new ArrayList<>(Arrays.asList(10,20,30,10,10, 10, 100, 15,40,35,20));		
		System.out.println("Minimum number:"+ Collections.min(numbers));
		System.out.println("Maximum number:"+ Collections.max(numbers));
		System.out.println("Frequency of 10 is:"+ Collections.frequency(numbers, 10));
		
		//Collections methods - sort, reverse, shuffle
		List<Integer> list = new ArrayList<>(Arrays.asList(1000, 2000, 3000, 4000, 5000, 6000));
		Collections.sort(list);
		System.out.println("Sorted List of given numbers:"+ list);
		Collections.reverse(list);
		System.out.println("Reversed List of given numbers:"+ list);
		Collections.shuffle(list);
		System.out.println("Shuffled List of given numbers:"+ list);
		
		//Collections method - binarySearch()
		List<Integer> l1 = new ArrayList<>(Arrays.asList(101, 102, 103, 104,105));
		int index = Collections.binarySearch(l1, 103); // search the 5 object in the list
		System.out.println(index); // 103s index is 2
		
		// rotate method in Collections
		List<Integer> l2 = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9);
	//	List<Integer> l2 = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9));
		// rotating right by 2 positions - clockwise direction
		Collections.rotate(l2, 3);
		System.out.println(l2);
		// rotating left by 4 positions left - anticlock-wise rotation
		Collections.rotate(l2, -4);
		System.out.println(l2);
		System.out.println();
		
		// Creating an UnmodifiableList
		List<Integer> l3 = Arrays.asList(11,12,13,14,15);
		List<Integer> l4 = Collections.unmodifiableList(l3);
		System.out.println(l4);
		//l4.add(16); //java.lang.UnsupportedOperationException
		
	}

}
