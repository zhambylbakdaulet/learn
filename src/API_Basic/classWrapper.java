package API_Basic;

import java.util.ArrayList;
import java.util.Scanner;

public class classWrapper {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Введите число: ");
        String text = sc.nextLine();

        int sum = 0;

        int number = Integer.parseInt(text);

        for (int i = 0; i <= number; i++) {
            sum += i;

        }
        System.out.println("Итоговый сумма: " + sum);










    }
}
