package ZooEchoSystem.com.zoo.models;

public class Elephant extends Mammal {

    public Elephant(String name, int age) {
        super(name, age);
    }

    @Override
    public void eat() {
        System.out.println(getName() + ", the elephant uses its trunk to eat grass and fruits like bananas.");
    }
    @Override
    public void makeSound() {
        System.out.println(getName() + ", the elephant trumpets loudly: Pawoooo!");
    }
    @Override
    public void displayInformation() {
        System.out.println("Elephant's Info: Name is "+ getName() + ", age is " + getAge());
    }
}
