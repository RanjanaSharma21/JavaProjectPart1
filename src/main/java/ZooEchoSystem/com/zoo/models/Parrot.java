package ZooEchoSystem.com.zoo.models;

public class Parrot extends Bird {

    public Parrot(String name, int age) {
        super(name, age);
    }

    @Override
    public void eat() {
        System.out.println(getName() + ", the Parrot cracks open seeds and nibbles on tropical fruit.");
    }
    @Override
    public void makeSound() {
        System.out.println(getName() + ", the parrot whistles, says: 'Hello! Want a cracker?'");
    }
    @Override
    public void displayInformation() {
        System.out.println("Parrot's Info: Name is "+ getName() + ", age is " + getAge());
    }
}
