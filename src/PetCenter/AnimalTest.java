package PetCenter;

import java.util.Scanner;

public class AnimalTest {

    public static void main(String[] args) {
        getUserInput();
        displayPets();

        Animal animal1 = new Dog("Dog", "Luna");
        Animal animal2 = new Lizard("Lizard", "John");
        Animal animal3 = new Cat("Cat", "Johnny");

        Animal[] array1 = new Animal[3];

        array1[0] = animal1;
        array1[1] = animal2;
        array1[2] = animal3;

        for (Animal a : array1){
            System.out.println(a);
        }
    }

    public static void getUserInput() {
        Scanner sc = new Scanner(System.in);
        String welcomeMessage = "Welcome to the adoptive center!";

        System.out.println(welcomeMessage);
        System.out.println("How many animals would you like to register?: ");

        int amount = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < amount; i++){
            System.out.println("What type of animal #" + (i + 1) + " (dog, cat, lizard): ");
            String type = sc.nextLine().toLowerCase();

            if (type.equals("dog") ||  type.equals("cat") || type.equals("lizard")){
                System.out.println("you have registered " + type + ".");
            } else  {
                System.out.println("unvalid animal type.");
            }
        }





    }

    public static void displayPets() {


    }
}
