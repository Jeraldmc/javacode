package CollectionsProgram;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class UnmodifiableMapProgram {
	public static void main(String[] args) {
		// Creating a Modifiable Map
		Map<Integer, String> a1 = new HashMap<>();
		a1.put(10, "Jerry");
		a1.put(20, "Jose");
		a1.put(30, "Triny");
		System.out.println(a1);
		
		//Creating an unmodifiable Map
		Map<Integer, String> a2 = Collections.unmodifiableMap(a1);
		System.out.println(a2);
	//	a2.put(40,"Jesus"); throw an exception: java.lang.UnsupportedOperationException
		
		
	}

}
