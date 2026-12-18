//constructor is an type of method having same name as a class name
//and it inboot at object its like iteration.
//there are 2 types of constructor in java
//1.parameter
//2.non-parameter
//default constructor -we generally use constructor 
// to assign value whenever we are intilaize object.

class Employee
{
    //id,name,salary,age are global variable
    
    int id;
    String name;
    double salary;
    int age;

    //default constructor

    public Employee() 
    {
        System.out.println("Employee object is created");
    }

    //i,s,n,a are local varaible
    //Without this keyword    'this' is used to avoid naming conflicts
    // Employee(int i,String n,double s,int a)
    // {
    //     id=i;
    //     name=n;
    //     salary=s;
    //     age=a;

    // }

    //with this keyword
    Employee(int id,String name,double salary,int age){
        this.id=id;
        this.name=name;
        this.salary=salary;
        this.age=age;
    }
    public void display()
    {
        System.out.println("Name:"+name);
        System.out.println("ID: "+id);
        System.out.println("salary: "+salary);
        System.out.println("Age: "+age);
    }
}
class Constructor
{
    public static void main(String[] args) 
    {
        Employee e1=new Employee();
        Employee e2=new Employee(2,"Deepak",5000,20);
        Employee e3=new Employee(3,"Nithisri",50000,20);
        e2.display();
        e3.display();    
    }

}


