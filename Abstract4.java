package practice;

abstract class AbstractClass
{
        abstract void add(); //abstract method 1
        abstract void sub(); //abstract method 2
        void mul()           //Concrete Method 1
        {
                System.out.println("Exposing the logic 1");
        }
        static void div()           //Concrete Method 2
        {
                System.out.println("Exposing the logic 2");
        }
}


public class Abstract4 extends AbstractClass {
	
	 static void mod()
     {
             System.out.println("This logic will remain with  us");
     }
     public static void main(String[] args) 
     {
    	AbstractClass obj = new Abstract4();
    	// AbstractClass obj = new AbstractClass(); // can not instantiate the type abstract class / can not create object
    	 obj.add();
    	 obj.mul();
    	 obj.sub();
    	 mod();
                  
     }
     void add() 
     {
             System.out.println("This wlogic will be with us");
     }
     void sub() 
     {
             System.out.println("This wlogic will be with us");

     }

}
