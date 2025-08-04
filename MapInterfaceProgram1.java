package mapinterfaceprograms;

import java.util.HashMap;
import java.util.Map;

public class MapInterfaceProgram1 {
	public static void main(String[] args) {
		Map<Integer, String> m1 = new HashMap<Integer, String>();
		m1.put(100, "Adam");
		m1.put(101, "Ava");
		m1.put(102,"Caine");
		m1.put(103, "Jerry");
		System.out.println(m1);
		//To Check only the Key 
		m1.putIfAbsent(104, "Jose");
		System.out.println(m1);
		
		Map<Integer, String> m2 = new HashMap<Integer, String>();
		m2.put(1000, "Shiv");
		m2.put(1001, "Vishnu");
		m2.put(1002,"Bramah");
		m2.put(1003, "India");
		m2.putAll(m1);
		System.out.println(m2);
		
	}

}
