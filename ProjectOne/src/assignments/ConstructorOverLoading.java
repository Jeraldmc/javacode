package assignments;

public class ConstructorOverLoading {
	
			String name;
			int age;
   
		    // Default Constructor (No parameters)
		ConstructorOverLoading() {
		        name = "Unknown";
		        age = 0;
		        System.out.println("Default Constructor called");
		    }

		    // Parameterized Constructor (1 parameter)
		ConstructorOverLoading(String personName) {
		        name = personName;
		        age = 0;
		        System.out.println("Constructor with 1 parameter called");
		    }

		    // Parameterized Constructor (2 parameters)
		ConstructorOverLoading(String personName, int personAge) {
		        name = personName;
		        age = personAge;
		        System.out.println("Constructor with 2 parameters called");
		    }

		    // Method to display details
		    void displayInfo() {
		        System.out.println("Name: " + name + ", Age: " + age);
		    }

		    // Main method to run the program
		    public static void main(String[] args) {
		        // Using default constructor
		    	ConstructorOverLoading p1 = new ConstructorOverLoading();
		        p1.displayInfo();

		        // Using constructor with 1 argument
		        ConstructorOverLoading p2 = new ConstructorOverLoading("Java");
		        p2.displayInfo();

		        // Using constructor with 2 arguments
		        ConstructorOverLoading p3 = new ConstructorOverLoading("Java", 25);
		        p3.displayInfo();
		    }
	
}
