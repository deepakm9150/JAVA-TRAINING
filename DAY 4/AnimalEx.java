
class Animal
{
    int noOfLegs;
    boolean canWalk;

    void displayAnimal()
    {
        System.out.println("Number of Legs: " + noOfLegs);
        System.out.println("Can Walk: " + canWalk);
    }
}

class Mammal extends Animal
{
    String speciesName;
    String habitat;

    void displayMammal()
    {
        System.out.println("Species Name: " + speciesName);
        System.out.println("Habitat: " + habitat);
    }
}

class Dog extends Mammal
{
    String name;
    String breed;
    String color;

    void displayDog()
    {
        displayAnimal();
        displayMammal();

        System.out.println("Dog Name: " + name);
        System.out.println("Breed: " + breed);
        System.out.println("Color: " + color);
    }
}

public class AnimalEx{
    public static void main(String[] args)
    {
        Dog d = new Dog();

        d.noOfLegs = 4;
        d.canWalk = true;

        d.speciesName = "Dog";
        d.habitat = "Domestic";

        d.name = "Rocky";
        d.breed = "German Shepherd";
        d.color = "Brown";

        d.displayDog();
    }
}
