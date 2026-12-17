import java.util.Scanner;
public class Factorial {
    static void fact(int n){
        System.out.println("Factorail using itertion:");
        int p=1;
        for(int i=1;i<=n;i++){
            p=p*i;
        }
        System.out.println("Factorial :"+p);
    }

    static int fact1(int n){
        System.out.println("Factorial using recursion:");
        if(n==0 || n==1){return 1;}
        return n*fact1(n-1);
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a num:");
        int n=sc.nextInt();
        
        fact1(n);
    }
}
