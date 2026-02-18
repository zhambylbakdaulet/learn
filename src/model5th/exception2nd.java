package model5th;

import java.util.InputMismatchException;
import java.util.Scanner;

public class exception2nd {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        try {
            System.out.println("Enter student ID: ");
            int id=sc.nextInt();
            int list=sc.nextInt();

            System.out.println(id/list);
        }catch (InputMismatchException e) {
            System.out.println("Invalid Input");
        }catch (ArithmeticException e) {
            System.out.println("Division by zero");

        }finally {
            System.out.println("Finished");
        }


    }
    public static void withdraw() {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter amount to withdraw: ");
        try {
            int amount = sc.nextInt();
            int balance=1000;
            if(amount>balance) {
               throw new IllegalArgumentException("Insufficient Balance");
            }

            }catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());


        }
    }
}
