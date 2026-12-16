
public class Loops {
    public static void main(String[] args) {

        // 1. FOR LOOP - Print 1 to 10
        System.out.println("For Loop - Program 1");
        for (int i = 1; i <= 10; i++) {
            System.out.println(i);
        }

        // 2. FOR LOOP - Multiplication Table
        System.out.println("\nFor Loop - Program 2");
        int n = 5;
        for (int i = 1; i <= 10; i++) {
            System.out.println(n + " x " + i + " = " + (n * i));
        }

        // 3. WHILE LOOP - Print 1 to 10
        System.out.println("\nWhile Loop - Program 1");
        int j = 1;
        while (j <= 10) {
            System.out.println(j);
            j++;
        }

        // 4. WHILE LOOP - Sum of 1 to 10
        System.out.println("\nWhile Loop - Program 2");
        int k = 1, sum = 0;
        while (k <= 10) {
            sum += k;
            k++;
        }
        System.out.println("Sum = " + sum);

        // 5. DO-WHILE LOOP - Print 1 to 10
        System.out.println("\nDo-While Loop - Program 1");
        int a = 1;
        do {
            System.out.println(a);
            a++;
        } while (a <= 10);

        // 6. DO-WHILE LOOP - Even Numbers
        System.out.println("\nDo-While Loop - Program 2");
        int b = 2;
        do {
            System.out.println(b);
            b += 2;
        } while (b <= 20);
    }
}
