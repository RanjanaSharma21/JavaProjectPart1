package ZooEchoSystem.com.zoo.models;

public class Mammal extends Animal {

    public Mammal(String name, int age) {
        super(name, age);
    }

    @Override
    public void eat() {
        System.out.println("Mammal is eating");
    }
    @Override
    public void makeSound() {
        System.out.println("Mammal is making sound");
    }
    @Override
    public void displayInformation() {
        System.out.println("Mammal's information");
    }
}
