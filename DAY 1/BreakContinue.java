
public class BreakContinue {
    public static void main(String[] args) {

        // 1. BREAK Illustration
        System.out.println("Break Illustration:");

        for (int i = 1; i <= 10; i++) {
            if (i == 5) {
                break;
            }
            System.out.println(i);
        }

        // 2. CONTINUE Illustration
        System.out.println("\nContinue Illustration:");

        for (int i = 1; i <= 10; i++) {
            if (i == 5) {
                continue;
            }
            System.out.println(i);
        }
    }
}
