package ZooEchoSystem.com.zoo.models;

public class Eagle extends Bird {

    public Eagle(String name, int age) {
        super(name, age);
    }

    @Override
    public void eat() {
        System.out.println(getName() + ", the eagle swoops down and eats its prey.");
    }
    @Override
    public void makeSound() {
        System.out.println(getName() + ", the eagle lets out a high-pitched screech!");
    }
    @Override
    public void displayInformation() {
        System.out.println("Eagle's Info: Name is "+ getName() + ", age is " + getAge());
    }
}
