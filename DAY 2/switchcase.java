import java.util.Scanner;
public class switchcase {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        // System.out.println("Enter a choice(1-7):");
        // int day=sc.nextInt();
        // switch (day) {
        //     case 1:
        //         System.out.println("Monday-Weekday");
        //         break;
        //     case 2:
        //         System.out.println("Tuesday-Weekday");
        //         break;
        //     case 3:
        //         System.err.println("Wednesday-Weekday");
        //         break;
        //     case 4:
        //         System.out.println("Thursday-Weekday");
        //         break;
        //     case 5:
        //         System.out.println("Friday-Weekday");
        //         break;
        //     case 6:
        //         System.out.println("Saturday-Weekend");
        //         break;
        //     case 7:
        //         System.out.println("Sunday-Weekend");
        //         break;
        //     default:
        //         System.out.println("Invalid number");
        // }
        // sc.close();
        System.out.println("Enter day:");
        String day=sc.next();
        switch(day){
            case "Monday":
                System.out.println("Working day 1");
                break;
            case "Tuesday":
                System.out.println("Working day 2");
                break;

            case "Wednesday":
                System.out.println("Working day 3");
                break;
            case "Thursday":
                System.out.println("Working day 4");
                break;
            case "Friday":
                System.out.println("First weekend");
                break;
            case "Saturday":
                System.out.println("Second weekend");
                break;
            case "Sunday":
                System.out.println("LAst weekend");
                break;
            default:
                System.out.println("Inavild entry");
                break;

        }

        sc.close();
    }
}
