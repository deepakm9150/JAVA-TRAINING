import java.util.Scanner;
public class Fibanoci {
    //using for loop
    static void fib(int n){
        int a=0;
        int b=1;
        for(int i=1;i<=n;i++){
            System.out.print(a+" ");
            int c=a+b;
            a=b;
            b=c;
        }
    }
    //using while loop
    static void fib1(int n){
        int a=0;
        int b=1;
        int i=1;
        while(i<=n){
            System.out.print(a+" ");
            int c=a+b;
            a=b;
            b=c;
            i++;
        }
    }
    //using recursion
    static int fib2(int n){
        if (n==0){return 0;}
        if (n==1){return 1;}
        return fib2(n-1)+fib2(n-2);
    }
    public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    System.out.print("Enter a number :");
    int n=sc.nextInt();
    System.out.println("\nFibanocci series(for loop) :");
    fib(n);
    System.out.println("\nFibanocii series (while loop):");
    fib1(n);
    System.out.println("\nFibanocii series (Recursion):");
    for (int i=0;i<n;i++){
        System.out.print(fib2(i) +" ");
    }

    sc.close();
    }

    
}
