package Task_2;

import java.util.Scanner;

public class App {
    public static void application() {
        System.out.println("Welcome to currency converter");
        while (true) {
        System.out.println("Please choose from the following options:");
        System.out.println("1. Convert");
        System.out.println("2. Exit");
        Scanner sc = new Scanner(System.in);
        int choice = sc.nextInt();
        switch (choice) {
            case 1:
                App.execute();
                break;
            case 2:
                System.exit(0);
        }
    }

    }
    public static void execute(){
        System.out.println("Choose the value you want to convert:");
        System.out.println("1. USD");
        System.out.println("2. EUR");
        System.out.println("3. GBP");
        System.out.println("4. JPY");
        System.out.println("5. RUB");
        Scanner sc = new Scanner(System.in);
        Scanner sc2 = new Scanner(System.in);
        Scanner sc3 = new Scanner(System.in);
        String input = sc.nextLine();
        String code;
        double amount;
        System.out.println("Enter amount to convert:");
        amount = sc2.nextDouble();
        System.out.println("Enter currency Abbreviation(You can type 'All' to get every value):");
        System.out.println("1. USD");
        System.out.println("2. EUR");
        System.out.println("3. GBP");
        System.out.println("4. JPY");
        System.out.println("5. RUB");
        code = sc3.nextLine();
        if(code.equals("All")){
            CurrencyConverterApp.printAllConvertedCurrency(amount, Integer.parseInt(input) - 1);
        }
        else{
            int check = CurrencyConverterApp.getCode(code);
            if(check != -1){
                CurrencyConverterApp.printConvertedCurrency(amount, Integer.parseInt(input) - 1, check);
            }
        }

    }
}
