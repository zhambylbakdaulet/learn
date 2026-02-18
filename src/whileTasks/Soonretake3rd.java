package whileTasks;

import java.util.Scanner;

public class Soonretake3rd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.print("Enter a number: ");
            int num = sc.nextInt();
            if (num > 0) {
                System.out.println("real number: " + num);
            } else if (num == 0) {
                System.out.print("THE END");
                break;
            }
        }
    }
}