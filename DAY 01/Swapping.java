class Swapping {
    public static void main(String[] args) {
        // 1. Swap Variables Using a Temporary Variable
int a = 10, b = 20, temp;

temp = a;
a = b;
b = temp;

System.out.println("After Swapping:");
System.out.println("a = " + a);
System.out.println("b = " + b);


// 2. Swap Variables Using Arithmetic Operators

int x = 10, y = 20;

x = x + y;
y = x - y;
x = x - y;

System.out.println("After Swapping:");
System.out.println("x = " + x);
System.out.println("y = " + y); } }