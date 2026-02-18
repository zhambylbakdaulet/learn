package Projectnumber2;

import java.util.Scanner;

public class prob {
    static int balance = 1000;

    public static void main(String[] args) {
        mainMenu();
        login();

    }

    public static void mainMenu() {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("1. Проверить баланс");
            System.out.println("2. Снять деньги");
            System.out.println("3. Пополнить счёт");
            System.out.println("4. Выйти");

            int choice = sc.nextInt();
            switch (choice) {
                case 1:
//                        checkBalance();
                    break;
                case 2:
//                        withdrawMoney();
                    break;
                case 3:
//                        depositMoney();
                    break;
                case 4:
                    System.out.println("Спасибо за использование!!!");
                    return;
                default:
                    System.out.println("Неверный выбор , пробовайте ");

            }
        }

    }

    public static void login() {
        Scanner sc = new Scanner(System.in);
        int wrongAttempt = 0;

        while (true) {
            int passNumber = 1234;
            System.out.println("Введите PIN: ");
            int pass = sc.nextInt();

            if (passNumber == pass) {
                System.out.println("Welcome to Bankomat!!!");
                break;
            } else {
                System.out.println("Wrong password!!!");
                wrongAttempt++;
                if (wrongAttempt == 3) {
                    System.out.println("Exit");
                    break;


                }sc.close();


            }
        }
    }
}

