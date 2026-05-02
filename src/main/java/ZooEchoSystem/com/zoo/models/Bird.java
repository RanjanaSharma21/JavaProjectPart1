package ZooEchoSystem.com.zoo.models;

public class Bird extends Animal {

    public Bird(String name, int age) {
        super(name, age);
    }

    @Override
    public void eat() {
        System.out.println("Bird is eating");
    }
    @Override
    public void makeSound() {
        System.out.println("Bird is making sound");
    }
    @Override
    public void displayInformation() {
        System.out.println("Bird's information");
    }
}
