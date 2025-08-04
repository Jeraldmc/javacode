package test_programs;

public class Employee {

    double salary;
    double allowance;
    double incentives;
    // Constructor with one param
    Employee (double sal){
        salary = sal;
    }
    //Constructor with 2 param
    Employee(double sal, double allow){
        this(sal);
        allowance = allow;
    }

    Employee(double sal, double allow, double inc){
        this(sal, allow);
        incentives = inc;
    }

    public static void main(String[] args){

        Employee e1 = new Employee(12500.00, 3000.00, 5000.00);
        System.out.println("Salary:"+ e1.salary+"\n"
                +"Allowance:"+e1.allowance+"\n"
                +"Incentives:"+e1.incentives);

    }


}
