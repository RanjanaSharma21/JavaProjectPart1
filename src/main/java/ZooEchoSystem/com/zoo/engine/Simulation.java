package ZooEchoSystem.com.zoo.engine;
import ZooEchoSystem.com.zoo.models.*;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class Simulation {
    public static void main(String[] args) {


        Scanner sc = new Scanner(System.in);
        Registration user = new Registration();
        boolean validFlag = false;

        while (!validFlag) {
            System.out.println("Please enter your email address");
            String email = sc.nextLine();
            validFlag = user.setEmail(email);
        }

        validFlag = false;
        while (!validFlag) {
            System.out.println("Please enter your Username");
            validFlag = user.setUsername(sc.nextLine());
        }

        validFlag = false;
        while (!validFlag) {
            System.out.println("Please enter your password");
            validFlag = user.setPpassword(sc.nextLine());
        }

        Animal Lion = new Lion("Shivam", 6);
        Animal Elephant = new Elephant("Virat", 10);
        Animal Parrot = new Parrot("Tota", 1);
        Animal Eagle = new Eagle("Garud", 2);

        List<Animal> zooEcosystem = new ArrayList<>();
        zooEcosystem.add(Lion);
        zooEcosystem.add(Elephant);
        zooEcosystem.add(Parrot);
        zooEcosystem.add(Eagle);

        System.out.println("--- Zoo Ecosystem Simulation Starting ---");
        for (Animal animal : zooEcosystem) {
            animal.displayInformation(); // Shows unique info for each
            animal.makeSound();          // Every animal makes a different sound
            animal.eat();                // Different diets (meat vs plants)
            animal.sleep();              // Common behavior from parent class
            System.out.println("---------------------------------------");
        }
    }
}