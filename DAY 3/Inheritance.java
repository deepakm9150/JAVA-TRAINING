
class EmployeeDetails {
    int id;
    String name;
    double salary;
    int age;

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
        System.out.println("Age: " + age);
    }
}

// Types of Inheritance
// Single
// Multilevel
// Multiple
// Hierarchical
// Hybrid

// Parent class: Employee

// Child class 1
class SDE extends EmployeeDetails {
}

// Child class 2
class Sales extends EmployeeDetails {
}

// Child class 3
class Marketing extends EmployeeDetails {
}

public class Inheritance {
    public static void main(String[] args) {

        SDE s1 = new SDE();
        s1.id = 101;
        s1.name = "John";
        s1.salary = 50000;
        s1.age = 21;
        System.out.println("--- SDE Details ---");
        s1.display();

        Sales sl1 = new Sales();
        sl1.id = 102;
        sl1.name = "Deepak";
        sl1.salary = 80000;
        sl1.age = 23;
        System.out.println("--- Sales Details ---");
        sl1.display();

        Marketing m1 = new Marketing();
        m1.id = 103;
        m1.name = "David";
        m1.salary = 60000;
        m1.age = 24;
        System.out.println("--- Marketing Details ---");
        m1.display();
    }
}
