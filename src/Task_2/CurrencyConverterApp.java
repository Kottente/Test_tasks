package Task_2;

import java.util.Arrays;

public class CurrencyConverterApp {
    private static final double USD_TO_EUR = 0.85;
    private static final double USD_TO_GBP = 0.73;
    private static final double USD_TO_JPY = 110.25;
    private static final double USD_TO_RUB = 75.50;
    private static final double USD_TO_CNY = 6.45;
    private static final String[] CURRENCIES = {
            "USD - Доллар США",
            "EUR - Евро",
            "GBP - Фунт стерлингов",
            "JPY - Японская иена",
            "RUB - Российский рубль",
            "CNY - Китайский юань"
    };
    private static final String[] CURRENCY_CODES = {"USD", "EUR", "GBP", "JPY", "RUB", "CNY"};

    private static double convertToUSD(double amount, int currencyIndex) {
        return switch (currencyIndex) {
            case 0 -> amount;
            case 1 -> amount / USD_TO_EUR;
            case 2 -> amount / USD_TO_GBP;
            case 3 -> amount / USD_TO_JPY;
            case 4 -> amount / USD_TO_RUB;
            case 5 -> amount / USD_TO_CNY;
            default -> amount;
        };

    }
    private static double convertFromUSD(double amountInUSD, int currencyIndex) {
        return switch (currencyIndex) {
            case 0 -> amountInUSD; // USD
            case 1 -> amountInUSD * USD_TO_EUR;
            case 2 -> amountInUSD * USD_TO_GBP;
            case 3 -> amountInUSD * USD_TO_JPY;
            case 4 -> amountInUSD * USD_TO_RUB;
            case 5 -> amountInUSD * USD_TO_CNY;
            default -> amountInUSD;
        };
    }
    private static double convertCurrency(double amount, int fromCurrency, int toCurrency) {
        double amountInUSD = convertToUSD(amount, fromCurrency);
        return convertFromUSD(amountInUSD, toCurrency);
    }
    public static void printConvertedCurrency(double amount, int fromCurrency, int toCurrency) {
        System.out.println("Converted from " + amount + " " + CURRENCY_CODES[fromCurrency] + " to " + convertCurrency(amount, fromCurrency, toCurrency) + " " + CURRENCY_CODES[toCurrency]);
    }
    public static void printAllConvertedCurrency(double amount, int fromCurrency) {
        switch (fromCurrency){
            case 0:
                printConvertedCurrency(amount, fromCurrency, 1);
                printConvertedCurrency(amount, fromCurrency, 2);
                printConvertedCurrency(amount, fromCurrency, 3);
                printConvertedCurrency(amount, fromCurrency, 4);
                printConvertedCurrency(amount, fromCurrency, 5);
                break;
            case 1:
                printConvertedCurrency(amount, fromCurrency, 0);
                printConvertedCurrency(amount, fromCurrency, 2);
                printConvertedCurrency(amount, fromCurrency, 3);
                printConvertedCurrency(amount, fromCurrency, 4);
                printConvertedCurrency(amount, fromCurrency, 5);
                break;
            case 2:
                printConvertedCurrency(amount, fromCurrency, 0);
                printConvertedCurrency(amount, fromCurrency, 1);
                printConvertedCurrency(amount, fromCurrency, 3);
                printConvertedCurrency(amount, fromCurrency, 4);
                printConvertedCurrency(amount, fromCurrency, 5);
                break;
            case 3:
                printConvertedCurrency(amount, fromCurrency, 0);
                printConvertedCurrency(amount, fromCurrency, 1);
                printConvertedCurrency(amount, fromCurrency, 2);
                printConvertedCurrency(amount, fromCurrency, 4);
                printConvertedCurrency(amount, fromCurrency, 5);
                break;
            case 4:
                printConvertedCurrency(amount, fromCurrency, 0);
                printConvertedCurrency(amount, fromCurrency, 1);
                printConvertedCurrency(amount, fromCurrency, 2);
                printConvertedCurrency(amount, fromCurrency, 3);
                printConvertedCurrency(amount, fromCurrency, 5);
                break;
            case 5:
                printConvertedCurrency(amount, fromCurrency, 0);
                printConvertedCurrency(amount, fromCurrency, 1);
                printConvertedCurrency(amount, fromCurrency, 2);
                printConvertedCurrency(amount, fromCurrency, 3);
                printConvertedCurrency(amount, fromCurrency, 4);

        }

    }
    public static int getCode(String code){
        for (int i = 0; i < CURRENCY_CODES.length; i++) {
            if (CURRENCY_CODES[i].equals(code)) {
                return i;
            }
        }
        System.out.println("No such code found");
        return -1;
    }
}

