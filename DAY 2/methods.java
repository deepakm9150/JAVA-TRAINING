class methods {

    // 1. No Parameters - No Return Value
    static void display() {
        System.out.println("Hello Java");
    }

    // 2. Parameters - No Return Value
    static void add(int a, int b) {
        System.out.println("Addition: " + (a + b));
    }

    // 3. No Parameters - With Return Value
    static int getNumber() {
        return 100;
    }

    // 4. Parameters - With Return Value
    static int multiply(int a, int b) {
        return a * b;
    }

    public static void main(String[] args) {

        // Calling Type 1
        display();

        // Calling Type 2
        add(10, 20);

        // Calling Type 3
        int n = getNumber();
        System.out.println("Number: " + n);

        // Calling Type 4
        int result = multiply(5, 4);
        System.out.println("Multiplication: " + result);
    }
}