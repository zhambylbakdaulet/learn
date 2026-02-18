package API_Basic;

import java.util.ArrayList;
import java.util.Scanner;

public class ArrayPractice2nd {
    static ArrayList<Integer> num = new ArrayList<>();
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        mainNumber();
//        addNumber();
//        showNumber();
//        deleteNumber();


    }

    public static void mainNumber() {

        while (true) {
            System.out.println("1. Добавить число");
            System.out.println("2. Показать все число");
            System.out.println("3. Удалить по индексу");
            System.out.println("4. Выйти");

//            Scanner input = new Scanner(System.in);

            switch (input.nextInt()) {
                case 1:
                    addNumber();
                    break;
                case 2:
                    showNumber();
                    break;
                case 3:
                    deleteNumber();
                    break;
                case 4:
                    System.out.println("Спасибо за использование!!!");
                    return;
            }


        }

    }

    public static void addNumber() {
//        Scanner input = new Scanner(System.in);
//        ArrayList<Integer> num = new ArrayList<>();
        System.out.println("Напишите числу: ");
        for (int i = 0; i < 5; i++) {
            num.add(input.nextInt());

        }
        System.out.println(num);
    }

    public static void showNumber() {
//        if(!num.isEmpty()){
//            System.out.println("Текущий номер нет");
//        }
        System.out.println(num);


    }

    public static void deleteNumber() {
//        Scanner input = new Scanner(System.in);
        if (num.isEmpty()) {
            System.out.println("Не доступно");
            return;
        }


        System.out.println("Введите номер индекса: ");
        int index = input.nextInt();


        if (index >= 0 && index < num.size()) {
            num.remove(index);
            System.out.println("Удаленно");
        } else {
            System.out.println("Неверный индекс");
        }


    }
}







