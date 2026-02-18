package Projectnumber2;

import java.util.Scanner;

public class Bankomat {

    static int balance = 1000;

    public static void main(String[] args) {
        login();
        mainMenu();

    }

    public static void checkBalance() {
        System.out.println("Баланс: " + balance);

    }

    public static void withdrawMoney() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Введите сумму: ");
        int remove = sc.nextInt();
        if (remove > balance) {
            System.out.println("Недостаточно средств");
        } else if (remove > 10000) {
            System.out.println("Больше 10000 нельзя снять");
        } else {

            balance = balance - remove;
            System.out.println("Вы сняли: " + remove);
            System.out.println("Баланс: " + balance);
        }


    }

    public static void depositMoney() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Введите сумму: ");
        int add = sc.nextInt();
        balance = balance + add;
        System.out.println("Пополнено: " + add);
        System.out.println("Баланс: " + balance);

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
                    checkBalance();
                    break;
                case 2:
                    withdrawMoney();
                    break;
                case 3:
                    depositMoney();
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
                    System.exit(0);
                        break;

                }



            }

        }


    }
}
