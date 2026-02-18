import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            String operation;

            System.out.println();

            System.out.print("Enter first number: ");
            int number1 = sc.nextInt();
            System.out.print("Enter second number: ");
            int number2 = sc.nextInt();

            sc.nextLine();

            System.out.print("Choose one operation: [+, -, *, /]: ");
            operation = sc.nextLine();

            if (operation.equals("+")) {
                int sum = number1 + number2;

                System.out.print(number1 + " + " + number2 + " = " + sum);
            } else if (operation.equals("-")) {
                int sub = number1 - number2;

                System.out.print(number1 + " - " + number2 + " = " + sub);
            } else if (operation.equals("*")) {

                int mul = number1 * number2;

                System.out.print(number1 + " * " + number2 + " = " + mul);
            } else if (operation.equals("/")) {
                if (number2 == 0) {
                    System.out.print("Cannot divide by zero");
                } else {
                    int div = number1 / number2;

                    System.out.print(number1 + " / " + number2 + " = " + div);
                }
            } else if (operation.equals("exit")) {
                break;
            }
        }

    }
}






