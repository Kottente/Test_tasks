package Task_3;

import java.util.Scanner;

public class App {
    public static void execute(){
        Scanner scanner = new Scanner(System.in);
        String slength;
        int length;
        String numbers = "123456789";
        while (true) {
            System.out.print("Enter designed length (from 8 to 12): ");
            slength = scanner.nextLine();
            boolean flag = false;
            for(int i = 0; i < slength.length(); i++){
                if(!numbers.contains(slength.substring(i,i+1))){
                    flag = true;
                    break;
                }
            }
            if(flag){
                System.out.println("Wrong input; try again");
                continue;
            }


            length = Integer.parseInt(slength);
            if (length >= 8 && length <= 12) {
                break;
            } else {
                System.out.println("Error: the length should be from 8-10. Try again.");
            }
        }
        String password = PasswordGenerator.generatePassword(length);
        System.out.println("Generated password: " + password);
    }
}
