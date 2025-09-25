package Task_1;

import java.util.Scanner;

public class App {
    public static void start(Gallows gallows) {
        System.out.println("Welcome to the gallows game");
        System.out.println("Enter the difficulty:");
        System.out.println("1. Hard (5 lives)");
        System.out.println("2. Normal (7 lives)");
        System.out.println("3. Easy (10 lives)");
        Scanner sc = new Scanner(System.in);
        int choice = sc.nextInt();
        switch(choice){
            case 1:
                gallows.setHp(5);
                break;
            case 2:
                gallows.setHp(7);
                break;
            case 3:
                gallows.setHp(10);
                break;
        }
    }
    public static void the_game(Gallows gallows) {
        while(true){

        System.out.println("Make your guess");
        Scanner sc = new Scanner(System.in);
        String choice = sc.next();
        if(gallows.getChosenWord().toLowerCase().contains(choice.toLowerCase())){
            System.out.println("You guessed correctly!");
            gallows.setUser_word(choice);
            if(gallows.getUser_word().equalsIgnoreCase(gallows.getChosenWord())){
                System.out.println("Congratulations! You`ve guessed correctly!");
                System.out.println("Your word is: " + gallows.getUser_word());
                break;
            }
        }
        else{
            System.out.println("Sorry, you didn't guess correctly!");
            gallows.decrHp();
            if(gallows.getHp() == 0){
                System.out.println("You lost!");
                gallows.drawGallows(gallows.getMxHp(),gallows.getHp());
                break;
            }
        }
        System.out.println("You have " + gallows.getHp() + " lives left!");
        gallows.drawGallows(gallows.getMxHp(),gallows.getHp());
        System.out.println("Your current word: " + gallows.getUser_word());
        }

    }

}
