package model5th;

import java.util.InputMismatchException;
import java.util.Scanner;

public class exception {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        try {
            System.out.println("Please enter the first number");
            int i = input.nextInt();
            System.out.println("Please enter the second number");
            int j = input.nextInt();
            System.out.println(i / j);
        } catch (ArithmeticException e) {
            e.getMessage();
            e.printStackTrace();
            System.out.println("Not devide zero");
        } finally {
            System.out.println("Finished");
            input.close();
        }


    }
}







