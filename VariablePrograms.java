package assignments;

public class VariablePrograms {
	    // Global variable (instance variable)
	    int globalVar = 100;	    

	    // Final variable (constant)
	    final int FINAL_VAR = 999;

	    public void display() {
	        // Local variable
	        int localVar = 50;
	        // Printing all variables
	        System.out.println("Local Variable: " + localVar);
	        System.out.println("Global Variable: " + globalVar);
	        System.out.println("Final Variable: " + FINAL_VAR);
	    }

	    public void modifyVariables() {
	        // localVar is not accessible here — it's only inside display()
	        globalVar = 200; // Modifying global variable is allowed
	        // FINAL_VAR = 1000; // ❌ Uncommenting this line will give an error: cannot assign a value to final variable
	        System.out.println("Modified Global Variable: " + globalVar);
	       
	    }

	    public static void main(String[] args) {
	    	VariablePrograms obj = new VariablePrograms();

	        obj.display();
	        obj.modifyVariables();
	    }
	


	
}
