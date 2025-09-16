package PetCenter;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Scanner;

public class AnimalTest {

    public static void main(String[] args) {
        getUserInput();


        int numberOfAnimals = 0;
        String petType = " ";
        String petName = " ";
    }

    public static void getUserInput() {
        Scanner sc = new Scanner(System.in);
        String welcomeMessage = "Welcome to the adoptive center!";

        System.out.println(welcomeMessage);
        System.out.println("How many animals would you like to register?: ");
        int numberOfAnimals = sc.nextInt();
        sc.nextLine();

        Animal[] pets = new Animal[numberOfAnimals];

        for (int i = 0; i < numberOfAnimals; i++) {
            System.out.println("\uD83D\uDC3E Enter what type animal you would like to register. \uD83D\uDC3E \n " +
                    "The type has to be either Cat, Dog or Lizard: ");
            String petType = sc.nextLine();

            System.out.println("\uD83C\uDFFB Enter the name of the animal you would like to register. \uD83C\uDFFB \n " +
                    "No specific requirements. Call it whatever you would like!: ");
            String petName = sc.nextLine();

            if (petType.equalsIgnoreCase("Dog")) {
                pets[i] = new Dog(" ", petName);
            } else if (petType.equalsIgnoreCase("Cat")) {
                pets[i] = new Cat(" ", petName);
            } else if (petType.equalsIgnoreCase("Lizard")) {
                pets[i] = new Lizard(" ", petName);
            } else {
                System.out.println("\uD83D\uDED1 Invalid pet type \uD83D\uDED1 \n Please retry and use either Cat, Dog or Lizard as a type. ");
                getUserInput();
            }

        }

        displayPets(pets);
    }

    public static void displayPets(Animal[] pets) {
        System.out.println("You have registered the following animals: ");
        System.out.println(Arrays.toString(pets));

    }
}
