package javaoopsprojects;
interface AnimalBehavior {
    void eat();
    void sleep();
    void makeSound();
}

abstract class Animal implements AnimalBehavior {
    String name;
    int age;

    public Animal(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void sleep() {
        System.out.println(name + " is sleeping... Zzz");
    }
    public abstract void displayInformation();
}
class Lion extends Animal {

    String furColor;

    public Lion(String name, int age, String furColor) {
        super(name, age);
        this.furColor = furColor;
    }

    public void eat() {
        System.out.println(name + " is eating meat! (Lions are carnivores)");
    }

    public void makeSound() {
        System.out.println(name + " says: ROARRR!");
    }

    public void displayInformation() {
        System.out.println("\n--- LION ---");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age + " years old");
        System.out.println("Fur Color: " + furColor);
    }
}
class Elephant extends Animal {

    String color;

    public Elephant(String name, int age, String color) {
        super(name, age);
        this.color = color;
    }

    public void eat() {
        System.out.println(name + " is eating plants and grass!");
    }

    public void makeSound() {
        System.out.println(name + " says: TRUMPET SOUND!");
    }

    public void displayInformation() {
        System.out.println("\n--- ELEPHANT ---");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age + " years old");
        System.out.println("Color: " + color);
    }
}

class Parrot extends Animal {

    String color;  // Parrots have feather colors

    public Parrot(String name, int age, String color) {
        super(name, age);
        this.color = color;
    }

    public void eat() {
        System.out.println(name + " is eating seeds and fruits!");
    }

    public void makeSound() {
        System.out.println(name + " says: SQUAWK SQUAWK! Hello!");
    }
    public void displayInformation() {
        System.out.println("\n--- PARROT ---");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age + " years old");
        System.out.println("Feather Color: " + color);
    }
}

public class Zoo {
    public static void main(String[] args) {
        System.out.println("   WELCOME TO THE ZOO!");

        Lion lion1 = new Lion("King", 5, "Golden");
        Elephant elephant1 = new Elephant(" bumo", 10, "Gray");
        Parrot parrot1 = new Parrot("telay", 2, "Green");


        lion1.displayInformation();
        lion1.makeSound();
        lion1.eat();
        lion1.sleep();

        elephant1.displayInformation();
        elephant1.makeSound();
        elephant1.eat();
        elephant1.sleep();

        parrot1.displayInformation();
        parrot1.makeSound();
        parrot1.eat();
        parrot1.sleep();

        System.out.println(" The End!");
    }
}

