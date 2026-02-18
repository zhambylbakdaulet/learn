package whileTasks;

import java.util.Scanner;

public class Soonretake {


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //Найти второе число, делящееся на 7, в диапазоне 1–100. - while
        int num = 0;
        int whichOne = 3;
        for (int i = 1; i <= 100; i++) {
            if (((i % 7) == 0) && ((i / 7) == whichOne)) {
                num = i;

                break;
            }

        }
        System.out.println(num);






    }
}
