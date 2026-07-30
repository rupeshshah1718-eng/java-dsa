import java.util.Scanner;

public class Calculator {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        double num1;
        double num2;
        double result = 0;

        String operator;

        System.out.print("Enter first number: ");
        num1 = scanner.nextDouble();

        System.out.print("Enter operator (+, -, *, /, ^): ");
        operator = scanner.next();

        System.out.print("Enter second number: ");
        num2 = scanner.nextDouble();

        switch (operator) {

            case "+" -> result = num1 + num2;

            case "-" -> result = num1 - num2;

            case "*" -> result = num1 * num2;

            case "/" -> {
                if (num2 == 0) {
                    System.out.println("Cannot divide by zero.");
                    scanner.close();
                    return;
                }
                result = num1 / num2;
            }

            case "^" -> result = Math.pow(num1, num2);

            default -> {
                System.out.println("Invalid operator.");
                scanner.close();
                return;
            }
        }

        System.out.println("Result = " + result);

        scanner.close();
    }
}