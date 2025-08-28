import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Tiger tiger = new Tiger();
        Dolphin dolphin = new Dolphin();
        Penguin penguin = new Penguin();

        // for getting input
        Scanner keyboard = new Scanner(System.in);

        // for loop continuation - 1 represents true
        int continueOuterLoop = 1;
        int continueInnerLoop = 1;

        // for menu choice
        int menuChoice = 1;
        /** TODO 8: create a menu system to work with the Animal selected
         *          use the switch provided below
         **/
        do {
            switch (animalChoiceMenu(keyboard)) {
                case 1:
                    do {
                        System.out.println("The animal which is chosen is : " + tiger.getNameOfAnimal());
                        // get menu choice
                        menuChoice = animalDetailsManipulationMenu(keyboard, tiger);
                        switch (menuChoice) {
                            case 1:
                                System.out.println("Enter speed: ");
                                tiger.setSpeed(keyboard.nextInt());
                                System.out.println("Enter number of stripes: ");
                                tiger.setNumberOfStripes(keyboard.nextInt());
                                System.out.println("Enter sound of roar: ");
                                tiger.setSoundOfRoar(keyboard.nextInt());
                                System.out.println("Enter age: ");
                                tiger.setAge(keyboard.nextInt());
                                System.out.println("Enter height: ");
                                tiger.setHeight(keyboard.nextInt());
                                System.out.println("Enter weight: ");
                                tiger.setWeight(keyboard.nextInt());
                                break;
                            case 2:
                                System.out.println("Speed: " + tiger.getSpeed());
                                System.out.println("Number of stripes: " + tiger.getNumberOfStripes());
                                System.out.println("Sound of roar: " + tiger.getSoundOfRoar());
                                System.out.println("Age: " + tiger.getAge());
                                System.out.println("Height: " + tiger.getHeight());
                                System.out.println("Weight: " + tiger.getWeight());
                                break;
                            case 3:
                                tiger.walking();
                                break;
                            case 4:
                                tiger.eatingFood();
                                tiger.eatingCompleted();
                                break;
                            default:
                                System.out.println("Not supported");

                        }
                        System.out.println("Continue with this animal ? (Enter 1 for yes/ 2 for no):");
                        continueInnerLoop = keyboard.nextInt();
                    } while(continueInnerLoop == 1);

                    break;
                case 2:
                    do {
                        System.out.println("The animal which is chosen is : " + dolphin.getNameOfAnimal());
                        // get menu choice
                        menuChoice = animalDetailsManipulationMenu(keyboard, dolphin);
                        switch (menuChoice) {
                            case 1:
                                System.out.println("Enter swimming speed: ");
                                dolphin.setSwimmingSpeed(keyboard.nextInt());
                                System.out.println("Enter color: ");
                                dolphin.setColor(keyboard.next());
                                System.out.println("Enter age: ");
                                dolphin.setAge(keyboard.nextInt());
                                System.out.println("Enter height: ");
                                dolphin.setHeight(keyboard.nextInt());
                                System.out.println("Enter weight: ");
                                dolphin.setWeight(keyboard.nextInt());
                                break;
                            case 2:
                                System.out.println("Swimming speed: " + dolphin.getSwimmingSpeed());
                                System.out.println("Color: " + dolphin.getColor());
                                System.out.println("Age: " + dolphin.getAge());
                                System.out.println("Height: " + dolphin.getHeight());
                                System.out.println("Weight: " + dolphin.getWeight());
                                break;
                            case 3:
                                dolphin.swimming();
                                break;
                            case 4:
                                dolphin.eatingFood();
                                dolphin.eatingCompleted();
                                break;
                            default:
                                System.out.println("Not supported");

                        }
                        System.out.println("Continue with this animal ? (Enter 1 for yes/ 2 for no):");
                        continueInnerLoop = keyboard.nextInt();
                    } while(continueInnerLoop == 1);
                    break;

                case 3:
                    do {
                        System.out.println("The animal which is chosen is : " + penguin.getNameOfAnimal());
                        menuChoice = animalDetailsManipulationMenu(keyboard, penguin);
                        switch(menuChoice) {
                            case 1:
                                System.out.println("Is penguin swimming? (true/false)");
                                penguin.setSwimming(keyboard.next().equals("true"));
                                System.out.println("Enter walk speed: ");
                                penguin.setWalkSpeed(keyboard.nextInt());
                                System.out.println("Enter swim speed: ");
                                penguin.setSwimSpeed(keyboard.nextInt());
                                System.out.println("Enter age: ");
                                penguin.setAge(keyboard.nextInt());
                                System.out.println("Enter height: ");
                                penguin.setHeight(keyboard.nextInt());
                                System.out.println("Enter weight: ");
                                penguin.setWeight(keyboard.nextInt());
                                break;
                            case 2:
                                System.out.println("Penguin is swimming: " + penguin.isSwimming());
                                System.out.println("Walking speed: " + penguin.getWalkSpeed());
                                System.out.println("Swimming speed: " + penguin.getSwimSpeed());
                                System.out.println("Age: " + penguin.getAge());
                                System.out.println("Height: " + penguin.getHeight());
                                System.out.println("Weight: " + penguin.getWeight());
                                break;
                            case 3:
                                if (penguin.isSwimming()) {
                                    penguin.swimming();
                                } else {
                                    penguin.walking();
                                }
                                break;
                            case 4:
                                penguin.eatingFood();
                                penguin.eatingCompleted();
                                break;
                            default:
                                System.out.println("Not supported");
                        }
                        System.out.println("Continue with this animal ? (Enter 1 for yes/ 2 for no):");
                        continueInnerLoop = keyboard.nextInt();
                    } while(continueInnerLoop == 1);
                    break;
                default:
                    System.out.println("Sorry no such animal available.");
            }

            System.out.println("Continue main Zoo menu? (Enter 1 for yes/ 2 for no):");
            continueOuterLoop = keyboard.nextInt();

        } while(continueOuterLoop == 1);

    }

    private static int animalChoiceMenu(Scanner keyboard) {
        int choiceGivenByUser;

        System.out.println("******* ZOO ANIMAL choice menu ******");
        System.out.println("1. Tiger");
        System.out.println("2. Dolphin");
        System.out.println("3. Penguin");

        System.out.println("Enter choice of animal:");
        choiceGivenByUser = keyboard.nextInt();
        return choiceGivenByUser;
    }

    private static int animalDetailsManipulationMenu(Scanner keyboard, Animal animal) {
        int choiceGivenByUser;

        System.out.println("******* ANIMAL details menu for: " + animal.getNameOfAnimal() + " ******");
        System.out.println("1. Set properties");
        System.out.println("2. Display properties");
        System.out.println("3. Display movement");
        System.out.println("4. Display eating");

        System.out.println("Enter choice (1-4):");
        choiceGivenByUser = keyboard.nextInt();
        return choiceGivenByUser;

    }
}



