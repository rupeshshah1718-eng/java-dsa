import java.util.Scanner;

public class shopping {
    public static void main(String[] args) {

        // Shopping cart program

        Scanner scanner = new Scanner(System.in);

        String item;
        double price;
        int quantity;
        char currency = '$';
        double total;

        System.out.print("What item would you like to buy? ");
        item = scanner.nextLine();

        System.out.print("What is the price for each? ");
        price = scanner.nextDouble();

        System.out.print("How many would you like to order? ");
        quantity = scanner.nextInt();

        total = quantity * price;

        System.out.println("\nYou have bought " + quantity + " " + item + "(s)");
        System.out.printf("Your total is %c%.2f%n", currency, total);

        scanner.close();
    }
}