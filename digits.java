
import java.util.Scanner;

public class digits {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = Math.abs(sc.nextInt());

        int sum = 0;
        int count = 0;

        int temp = num;

        do {
            int digit = temp % 10;
            sum += digit;
            count++;
            temp /= 10;
        } while (temp > 0);

        System.out.println("Sum of digits: " + sum);
        System.out.println("Number of digits: " + count);

        sc.close();
    }
}
