import java.util.Scanner;

class op{
    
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

        String day = "Sunday";

        if(day =="Friday")
        {
            System.out.println("It is First weekend");
        }
        else if(day == "Saturday")
        {
            System.out.println("Second weekend");
        }
        else if(day == "Sunday")
        {
            System.out.println("Last weekend");
        }
        else
        {
            System.out.println("Working Day");
        }
    }
}