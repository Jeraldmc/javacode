package collectionframework;

import java.util.ArrayList;

public class CollectionProgram1 {

	public static void main(String[] args) {
		ArrayList a1 = new ArrayList();
		ArrayList<Integer> a2 = new ArrayList<Integer>();
		a1.add(true);
		a1.add(1, a2);
		a2.add(500);
		System.out.println(a1);
		System.out.println(a2);
	//	a1.add
		
		boolean b1 = a2.isEmpty();
		System.out.println(b1);
		
	}
}