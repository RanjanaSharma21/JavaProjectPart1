package ZooEchoSystem.com.zoo.models;

public abstract class Animal implements AnimalBehaviour {

    public String name;
    public int age;

    public Animal(String name, int age) {
        this.name = name;
        this.age = age;
        System.out.println("Animal " + this.name + " with age " + this.age + " added in the zoo.");
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    @Override
    public void sleep() {
        System.out.println(getName() + "'s eye is closed, it is sleeping");
    }

    public abstract void displayInformation();
}
