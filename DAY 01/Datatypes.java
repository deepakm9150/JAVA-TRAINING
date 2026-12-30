import java.util.Scanner;


class Datatypes
{
    public static void main(String[] args)
    {
       //datatypes

      // byte - 1 byte -8 bits
       //from - 127 to 128
       //char - 2 byte -16 bits
       //int - 4 byte - 32 bits
       //float - 4 byte - 32 bits
       //long - 8 byte - 32 bits
       //double - 8 byte - 64 bits
       //string - not defined

      // byte a=20;
      // char ch='A';
       //int x =28;
       //float f=2.5f;
       //long l = 938112938;
       //double d = 78.31213;
       //String str = "Java";

       



      Scanner sc= new Scanner(System.in);

       //System.out.println("enter a:");
       //int a = sc.nextInt();
       //System.out.println("enter b:");
       //int b = sc.nextInt();

       //System.out.println("Sum : "+(a+b));

        //sc.close();
        System.out.print("Enter name :");
        String name = sc.nextLine();

        System.out.println("Enter age :");
        int age = sc.nextInt();

        
        System.out.println("CGPA :");
        float cgpa = sc.nextFloat();

        System.out.println("Grade :");
        String grade = sc.next();

        System.out.println("student details");

        System.out.println("Name :"+name+"\nAge :"+age+"\nCGPA :"+cgpa+"\nGrade :"+grade);

        sc.close();

    }
}
