
import java.util.Scanner;

public class CurrencyConverter {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Currency Selection
        System.out.println("Available Currencies:");
        System.out.println("1. USD");
        System.out.println("2. INR");
        System.out.println("3. EUR");

        System.out.print("Enter Base Currency: ");
        String baseCurrency = sc.next().toUpperCase();

        System.out.print("Enter Target Currency: ");
        String targetCurrency = sc.next().toUpperCase();

        // Amount Input
        System.out.print("Enter Amount: ");
        double amount = sc.nextDouble();

        double exchangeRate = 0;

        // Currency Rates (Example Rates)
        if (baseCurrency.equals("USD") && targetCurrency.equals("INR")) {
            exchangeRate = 83.0;
        } else if (baseCurrency.equals("INR") && targetCurrency.equals("USD")) {
            exchangeRate = 0.012;
        } else if (baseCurrency.equals("USD") && targetCurrency.equals("EUR")) {
            exchangeRate = 0.92;
        } else if (baseCurrency.equals("EUR") && targetCurrency.equals("USD")) {
            exchangeRate = 1.08;
        } else if (baseCurrency.equals("INR") && targetCurrency.equals("EUR")) {
            exchangeRate = 0.011;
        } else if (baseCurrency.equals("EUR") && targetCurrency.equals("INR")) {
            exchangeRate = 90.0;
        } else if (baseCurrency.equals(targetCurrency)) {
            exchangeRate = 1;
        } else {
            System.out.println("Invalid Currency Selection!");
            return;
        }

        // Currency Conversion
        double convertedAmount = amount * exchangeRate;

        // Display Result
        System.out.println("Converted Amount: " + convertedAmount + " " + targetCurrency);

        sc.close();
    }
}
