package whileTasks;

import java.util.Scanner;

public class Soonretake2nd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //Пользователь вводит числа подряд. Нужно остановить ввод, когда он введёт отрицательное число
        while (true){
            System.out.print("Enter a number : ");
            int num = sc.nextInt();

            if(num > 0){
                System.out.println(" a positive number: " + num);


            } else  {
                System.out.println(" a negative number: "  + num);
                System.out.print("THE END");
                break;

            }

        }


        sc.close();
    }
}
