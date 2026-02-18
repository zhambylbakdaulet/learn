import java.util.Scanner;

public class Calculatorpro {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the first number: ");
        int num1 = sc.nextInt();
        System.out.print("Enter the second number: ");
        int num2 = sc.nextInt();

        sc.nextLine();
        System.out.print("Choose one operation: [+, -, *, /] ");
        String operation = sc.nextLine();

        switch (operation) {
            case "+":
                int sum = num1 + num2;
                System.out.println(num1 + " + " + num2 + " = " + sum);
                break;
            case "-":
                int sub = num1 - num2;
                System.out.println(num1 + " - " + num2 + " = " + sub);
                break;
            case "*":
                int mul = num1 * num2;
                System.out.println(num1 + " * " + num2 + " = " + mul);
                break;
            case "/":
                if (num2 == 0) {
                    System.out.print("Cannot divide by zero");
                    break;
                }
                int div = num1 / num2;
                System.out.println(num1 + " / " + num2 + " = " + div);

                break;
            default:
                System.out.println(operation + " is not a valid operation");

        }
    }
}
