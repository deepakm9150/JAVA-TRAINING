
class Person
{
    int id;
    String name;
    int age;

    void displayPerson()
    {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

class Dancer extends Person
{
    String danceType;

    void displayDancer()
    {
        displayPerson();

        System.out.println("Dance Type: " + danceType);
    }
}

public class InheritancePractice{
    public static void main(String[] args)
    {
        Dancer d = new Dancer();

        d.id = 101;
        d.name = "Deepak";
        d.age = 20;
        d.danceType = "Hip Hop";

        d.displayDancer();
    }
}
