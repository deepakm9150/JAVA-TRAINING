import java.util.Scanner;
public class pattern {
// Print a square pattern using *
//     static void pattern(int num){
//         for(int i=1;i<=num;i++){
//             for(int j=1;j<=num;j++){
//                 System.out.print("*");
//             }
//             System.out.println();
//         }
//     }
//     public static void main(String[] args){
//         Scanner sc=new Scanner(System.in);
//         System.out.println("Enter a number:");
//         int num=sc.nextInt();
//         pattern(num);
    
//     }
    
// }


//print a rectangle where ech rows all element  represent row number
        static void rect(int a,int b){
            for(int i=1;i<=a;i++){
                for(int j=1;j<=b;j++){
                    System.err.print(i+" ");
                }
                System.err.println();
            }
        }

        public static void main(String[] args){
            int a=4;
            int b=5;
            rect(a,b);
        }
    }