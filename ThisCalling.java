package practice;

//One constructor calling another constructor is known as constructor chaining
//To support constructor chaining, Java provides this() and super() calling statements
//this() is used to call another constructor of the same class
//this() should always be in the 1st line of constructor

class Constructor1{
    Constructor1(){
    	
        System.out.println("This is Constructor1");
    }

    Constructor1(int a){
        this();    
        System.out.println("This Constructor with single parameterized");
    }

    Constructor1(String s, int b){
        this(100);
        System.out.println("This is constructor with 2 params");
    }
}


class Constructor2 extends Constructor1{
    Constructor2(){
     //   this("Jerry", 50);
    	super();
        System.out.println("This is calling child class constructor");
    }
}

public class ThisCalling {

	public static void main(String[] args) {
		
		Constructor2 a = new Constructor2();
		System.out.println("===================="); 
		
	     Constructor1 c1 = new Constructor1();
	        System.out.println("====================");

	        Constructor1 c2 = new Constructor1(1000);
	        System.out.println("====================");

	        Constructor1 c3 = new Constructor1("Jerald", 10000);
	        System.out.println("====================");
	    }

	}


