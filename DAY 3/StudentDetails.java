
class Student {

    // Attributes
    String name;
    int rollno;
    int age;
    double cgpa;

    // Parameterized Constructor
    Student(String n, int r, int a, double c) {
        name = n;
        rollno = r;
        age = a;
        cgpa = c;
    }

    // Display Method
    void displayDetails() {
        System.out.println("Name : " + name);
        System.out.println("Roll No : " + rollno);
        System.out.println("Age : " + age);
        System.out.println("CGPA : " + cgpa);
        System.out.println("-------------------");
    }
}

public class StudentDetails {
    public static void main(String[] args) {

        // Creating 3 Student Objects
        Student s1 = new Student("Deepak", 101, 20, 9.3);
        Student s2 = new Student("John", 102, 21, 8.5);
        Student s3 = new Student("David", 103, 20, 9.0);

        // Displaying Student Details
        s1.displayDetails();
        s2.displayDetails();
        s3.displayDetails();
    }
}
