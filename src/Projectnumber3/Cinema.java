package Projectnumber3;



import OOP.Encapsulation.StudentObjects;

import java.awt.*;
import java.util.ArrayList;
import java.util.Scanner;

public class Cinema {
    private static double balance;
    protected static User currentUser;
    static Session session1;
    static Session session2;
    static Session session3;
    static Session session4;
    static double vipDiscount;
    protected static int discountPercent;

    public Cinema(double balance) {
        Cinema.balance = balance;
    }

    public double getBalance() {
        return balance;
    }

    public static void main(String[] args) {
        start();
    }

    public static void showMainMenu() {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("1.Посмотреть фильмы и сеансы ");
            System.out.println("2.Купить билет ");
            System.out.println("3.Пополнить баланс ");
            System.out.println("4.Мой профиль ");
            System.out.println("5.Возврат билета");
            System.out.println("6.Мои билеты");
            System.out.println("7.Выход ");

            switch (sc.nextInt()) {
                case 1:
                    showSessionFrom();
                    break;
                case 2:
                    handleBuyTicket();
                    break;
                case 3:
                    handleTopUp();
                    break;
                case 4:
                    currentUser.showInfo();
                    break;
                case 5:
                    cancelTicket();
                    break;
                case 6:
                    myTicket();
                    break;
                case 7:
                    System.out.println("Спасибо за использование!!!");
                    return;
            }
        }
    }


    public static void myTicket() {


        // Ваши текущий билеты:


        // Ticket ID: 34
        //Movie: Жездуха Кореяда (2025)
        //Start Time: 10:00
        //Price Paid: 2000.0
        //Buyer Name: bakdaulet

        // Ticket ID: 43
        // Movie: Бақыт құшағында (2025)
        // Start Time: 15:00
        // Price Paid:1280.0  -20.0%  со скидкой
        // Buyer Name: bakdaulet

            if (currentUser == null) {
                System.out.println("Пользователь не авторизован");
                return;
            }

            ArrayList<Ticket> tickets = currentUser.getTickets();
            if (tickets.isEmpty()) {
                System.out.println("У вас нет билетов.");
                return;
            }

            System.out.println("Ваши текущий билеты: ");
            for (Ticket ticket : tickets) {
                ticket.showInfo(vipDiscount);
            }
        }



        public static void start() {
        System.out.println("------------------------------------");
        System.out.println("        ДОБРО ПОЖАЛОВАТЬ В TICKETON        ");
        System.out.println("------------------------------------");
        Scanner sc = new Scanner(System.in);
        try {
            while (true) {
                System.out.print("Введите Ваше имя: ");
                String name = sc.nextLine();
                System.out.print("Введите Ваше возраст: ");
                int age = sc.nextInt();
                System.out.print("Введите сумма: ");
                int balance = sc.nextInt();
                System.out.println("Выберите статус (Basic / VIP): ");
                String status = sc.next();

                if (status.equals("VIP")) {
                    vipDiscount = 0.20;
                    currentUser = new VipUser(name, age, balance, vipDiscount);
                    currentUser.showInfo();
                    System.out.println(" VIP прошла успешно!");
                    break;
                } else if (status.equals("Basic")) {
                    currentUser = new User(name, age, balance);
                    System.out.println("Пользователя прошла успешно!");
                    break;
                }

            }
        } catch (Exception e) {
            System.out.println("Ошибка ввода!");
        }

        Movie movie = new Movie("Жездуха Кореяда (2025)", 110, 16, 2000);
        Movie movie1 = new Movie("Капитан Байтасов (2025)", 115, 18, 2200.0);
        Movie movie2 = new Movie("Бақыт құшағында (2025)", 96, 12, 1600);
        Movie movie3 = new Movie("Ауру (2025)", 120, 21, 2500.0);

        session1 = new Session(movie, "10:00", 50, 0, 1);
        session2 = new Session(movie1, "12:00", 50, 0, 1);
        session3 = new Session(movie2, "15:00", 50, 0, 1);
        session4 = new Session(movie3, "20:00", 50, 0, 1);

        System.out.println("Добро пожаловать...");
        showMainMenu();


    }

    public static void handleTopUp() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите сумму для пополнения: ");
        double amount = sc.nextDouble();

        if (amount <= 0) {
            System.out.println("Сумма должна быть больше нуля!");
            return;
        }
        currentUser.addMoney(amount);

        System.out.println("Пополнено: " + amount);
        System.out.println("Новый баланс: " + currentUser.getBalance());
    }

    public static void handleBuyTicket() {
        System.out.println("=== Покупка билета ===");
        Scanner sc = new Scanner(System.in);

        printSessionList();

        System.out.print("Выберите номер сеанса: ");
        int choice = sc.nextInt();

        Session selectedSession = null;




        switch (choice) {
            case 1 -> selectedSession = session1;
            case 2 -> selectedSession = session2;
            case 3 -> selectedSession = session3;
            case 4 -> selectedSession = session4;
            default -> {
                System.out.println(" Неверный номер сеанса!");
                return;
            }
        }
        System.out.println();


        if (!selectedSession.canBook()) {
            System.out.println(" Нет свободных мест на выбранный сеанс.");
            return;
        }

        Movie movie = selectedSession.getMovie();

        if (currentUser.getAge() < movie.getAgeLimit()) {
            System.out.println("Вам нет " + movie.getAgeLimit() + " лет. Покупка запрещена.");
            return;
        }

        double price = movie.getBasePrice();

        double paidPrice = currentUser.pay(price);

        if (paidPrice == -1) {
            return;
        }

        Ticket ticket = selectedSession.bookSeatsCount(currentUser, paidPrice);
        if (ticket == null) {
            System.out.println(" Ошибка при создании билета.");
            return;
        }


        currentUser.getTickets().add(ticket);
        System.out.println("Билет успешно куплен!");





        ticket.showInfo(vipDiscount);
        ticket.generateTicketId();


    }
     public static void cancelTicket() {
        Scanner sc = new Scanner(System.in);
         System.out.print("Введите Ticket ID: ");
         int ticketID = sc.nextInt();


         Ticket toRemove = null;
         for (Ticket tick : currentUser.getTickets()) {
             if (tick.getTicketId() == ticketID) {
                 toRemove = tick;
                 break;
             }
         }

         if (toRemove != null) {
             currentUser.getTickets().remove(toRemove);
             currentUser.addMoney(toRemove.getPricePaid());
             System.out.println("Билет успешно возвращен.");
         } else {
             System.out.println("Ticket ID не найден.");
         }
     }

    public static void printSessionList() {
        System.out.println(" Доступные сеансы для покупки ");
        System.out.println("1. " + session1.getMovie().getTitle() + " (" + session1.availableSeats() + " мест) " + session1.getStartTime() + " " + session1.getMovie().getBasePrice() + "₸");
        System.out.println("2. " + session2.getMovie().getTitle() + " (" + session2.availableSeats() + " мест) " + session2.getStartTime() + " " + session2.getMovie().getBasePrice() + "₸");
        System.out.println("3. " + session3.getMovie().getTitle() + " (" + session3.availableSeats() + " мест) " + session3.getStartTime() + " " + session3.getMovie().getBasePrice() + "₸");
        System.out.println("4. " + session4.getMovie().getTitle() + " (" + session4.availableSeats() + " мест) " + session4.getStartTime() + " " + session4.getMovie().getBasePrice() + "₸");
    }

    public static void showSessionFrom() {
        Scanner sc = new Scanner(System.in);
        while (true) {
            session1.showSession();
            session2.showSession();
            session3.showSession();
            session4.showSession();
            System.out.println("0. Назад в главное меню");

            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    session1.showSession();
                    break;
                case 2:
                    session2.showSession();
                    break;
                case 3:
                    session3.showSession();
                    break;
                case 4:
                    session4.showSession();
                    break;
                case 0:
                default:
                    System.out.println("Возврат в главное меню.");
                    return;
            }
        }

    }


}

