import java.util.Scanner;
class Recursion{
    //print 1 to n
    static void count(int n){
            if(n==0){ return; }
            count(n-1);
            System.out.print(n+" ");
        }
    //print n to 1
    static void  cnt(int n){
        if(n==0){return;}
        System.out.print(n+" ");
        cnt(n-1);

    }

    static int fact(int n){
        if(n==0 || n==1){
            return 1;
        }
        return n*fact(n-1);
        
    
    }
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter a number:");
        int n=sc.nextInt();
        System.out.println("1 to N:");
        count(n);
        System.out.println("\nN to 1:");
        cnt(n);
        System.out.println("\nFactorial :"+fact(n));
        sc.close();
    }
}