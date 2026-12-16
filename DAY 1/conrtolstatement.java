import java.util.Scanner;

class controlstatement{
    
    public static void main(String[] agrs){
         Scanner sc = new Scanner(System.in);

        // System.out.println("Enter Age :");
        // int age = sc.nextInt();

        // if(age<18)

        // {
        //     System.out.println("Users cannot vote");

        // }
        // else
        // {
        //     System.out.println("Users can vote");
        // }

        // String day = "Sunday";

        // if(day =="Friday")
        // {
        //     System.out.println("It is First weekend");
        // }
        // else if(day == "Saturday")
        // {
        //     System.out.println("Second weekend");
        // }
        // else if(day == "Sunday")
        // {
        //     System.out.println("Luffy dayyyyyy");
        // }
        // else
        // {
        //     System.out.println("Working Day");
        // }

        int age = 25;
        boolean is_citizen = false;

        if(age >=18)
        {
        if(is_citizen)
        {
            System.out.println("User can vote");
        }
        else
        {
            System.out.println("Age is vaild but user is not citizen");
        }
    }
    else
    {
        System.out.println("User cannot vote");
    }
    }
}