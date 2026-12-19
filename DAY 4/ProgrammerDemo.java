
class Programmer
{
    int empId;
    String name;
    long phone;

    void displayProgrammer()
    {
        System.out.println("Employee ID: " + empId);
        System.out.println("Name: " + name);
        System.out.println("Phone: " + phone);
    }
}

class Senior extends Programmer
{
    int yearOfExp;

    void displaySenior()
    {
        System.out.println("Years of Experience: " + yearOfExp);
    }
}

class Intern extends Senior
{
    int noOfProjects;

    void displayIntern()
    {
        displayProgrammer();
        displaySenior();

        System.out.println("Number of Projects: " + noOfProjects);
    }
}

public class ProgrammerDemo{
    public static void main(String[] args)
    {
        Intern i = new Intern();

        i.empId = 101;
        i.name = "Deepak";
        i.phone = 9876543210L;
        i.yearOfExp = 5;
        i.noOfProjects = 3;

        i.displayIntern();
    }
}
