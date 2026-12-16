
import java.util.Scanner;

public class SumAverage {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Get two long values
        System.out.print("Enter first number: ");
        long a = sc.nextLong();

        System.out.print("Enter second number: ");
        long b = sc.nextLong();

        // Calculate sum and average
        long sum = a + b;
        double average = sum / 2.0;

        // Display results
        System.out.println("Sum = " + sum);
        System.out.println("Average = " + average);

        sc.close();
    }
}
