package Projectnumber4;

import java.util.ArrayList;
import java.util.Scanner;


public class Faculty {
    static Scanner input =new Scanner(System.in);
    static ArrayList<Faculty> faculties=new ArrayList<Faculty>();

    public static void main(String[] args) {
        menu();
    }
    public static void menu() {
//        Scanner input = new Scanner(System.in);
       while (true) {
           System.out.println("1. Добавить студента");
           System.out.println("2. Список студентов");
           System.out.println("3. Найти по имену");
           System.out.println("4. Добавить группу");
           System.out.println("5. Добавить студента в группу");
           System.out.println("6. Показать группу");
           System.out.println("7. Студента старше N");
           System.out.println("8. Средняя оценка");
           System.out.println("9. Выход");

           switch (input.nextInt()) {
               case 1:
                   addStudent();
                   break;
               case 2:
                   listStudent();
                   break;
               case 3:
                   findStudent();
               case 4:
                   addGroup();
                   break;
               case 5:
                   addwithGroup();
                   break;
               case 6:
                   showGroup();
                   break;
               case 7:
                   showbyNumber();
                   break;
               case 8:
                   gpaStudent();
                   break;
               case 9:
                   System.out.println("Спасибо за использования!!!");
                   return;


           }
       }
    }
    public static void addStudent() {

        System.out.println();
        

    }

    public static void listStudent() {

    }

    public static void findStudent() {

    }

    public static void addGroup() {

    }

    public static void addwithGroup() {

    }

    public static void showGroup() {

    }

    public static void showbyNumber() {

    }

    public static void gpaStudent() {

    }




}
