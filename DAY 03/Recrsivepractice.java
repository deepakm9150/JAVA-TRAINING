import java.util.Scanner;
public class Recrsivepractice {
    static void count(int n){
        if(n==0){return;}
        count(n-1);
        if(n%2==0){System.out.print(n+" ");}
    }

    static int s(int n){
        if(n==0){return 0;}
        return (n%10)+s(n/10);
      
    }
    static int c(int n){
        if(n==0){return 0;}
        return 1+c(n/10);
    }
    public static void main(String[] args){
        Scanner sc =new Scanner(System.in);
        System.err.print("Enter a number:");
        int n=sc.nextInt();
        System.out.print("Even numbrs:");
        count(n);
        System.out.println("\nSum of digits:"+s(n));
        System.out.println("No.of of digits:"+c(n));

        sc.close();
    }
    
}
