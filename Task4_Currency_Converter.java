import java.util.Scanner;

public class Task4_Currency_Converter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Step 1: Currency selection
        System.out.println("Available currencies: USD, EUR, INR");
        System.out.print("Enter base currency: ");
        String base = sc.next().toUpperCase();

        System.out.print("Enter target currency: ");
        String target = sc.next().toUpperCase();

        // Step 2: Amount input
        System.out.print("Enter amount to convert: ");
        double amount = sc.nextDouble();

        // Step 3: Fixed exchange rates (base: USD)
        double usdToInr = 83.0;
        double usdToEur = 0.92;

        // Convert base currency to USD first
        double amountInUSD = 0;
        switch (base) {
            case "USD":
                amountInUSD = amount;
                break;
            case "INR":
                amountInUSD = amount / usdToInr;
                break;
            case "EUR":
                amountInUSD = amount / usdToEur;
                break;
            default:
                System.out.println("Unsupported base currency.");
                sc.close();
                return;
        }

        // Convert USD to target currency
        double convertedAmount = 0;
        switch (target) {
            case "USD":
                convertedAmount = amountInUSD;
                break;
            case "INR":
                convertedAmount = amountInUSD * usdToInr;
                break;
            case "EUR":
                convertedAmount = amountInUSD * usdToEur;
                break;
            default:
                System.out.println("Unsupported target currency.");
                sc.close();
                return;
        }

        // Step 4: Display result
        System.out.println(amount + " " + base + " = " + convertedAmount + " " + target);

        sc.close();
    }
}