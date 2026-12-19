//there are two ways 
//abstract class  >> some methods implemented and somme not.
//interface


//Using Abstract class

// abstract class A
// {
//     abstract void display();//declaration 
//     void calculate()   //implementation
//     {
//         int a=10;
//         int b=20;      //we can't create obj of abstract class
//         System.out.println(a+b);
//     }
// }
// class B extends A{
//     @Override
//     void display(){
//         System.out.println("child of A");
//     }
// }

// class Abstraction {
//     public static void main(String[] args){
//         B obj =new B();
//         obj.display();
//         obj.calculate();
//     }
// }

///Abstraction using interface

interface A
{
    void display();  // declaration

    
}

class B implements A
{
    @Override
    public void display()
    {
        System.out.println("Child of A");
    }

    void calculate()   // implementation
    {
        int a = 10;
        int b = 20;

        System.out.println(a + b);
    }
}

class Abstraction
{
    public static void main(String[] args)
    {
        B obj = new B();

        obj.display();
        obj.calculate();
    }
}