package ZooEchoSystem.com.zoo.models;

public class Lion extends Mammal {

    public Lion(String name, int age) {
        super(name, age);
    }

    @Override
    public void eat() {
        System.out.println(getName() + ", the lion eats meat.");
    }
    @Override
    public void makeSound() {
        System.out.println(getName() + ", the lion roars!");
    }
    @Override
    public void displayInformation() {
        System.out.println("Lion's Info: Name is "+ getName() + ", age is " + getAge());
    }
}
