package Projectnumber3;


import java.util.ArrayList;

public class User {
    protected String name;
    protected int age;
    protected double balance;

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

//    public double getVipDiscount() {
//        return vipDiscount;
//    }
//
//    public void setVipDiscount(double vipDiscount) {
//        this.vipDiscount = vipDiscount;
//    }


    public void setName(String name) {
        this.name = name;
    }


    public double getBalance() {

        return balance;
    }

    public double getDiscountPercent() {
        return 0;
    }


    public void setBalance(double balance) {

        this.balance = balance;
    }

    public User(String name, int age, double balance) {
        this.name = name;
        this.age = age;
        this.balance = balance;
//           this.vipDiscount=vipDiscount;
    }

    public double pay(double amount) {
        if (amount > balance) {
            System.out.println("Недостаточно средств.");
            return -1;
        } else {
            this.balance -= amount;
            return amount;
        }
    }

    public void addMoney(double amount) {
        balance = balance + amount;
        System.out.println("Пополнено: " + amount);
        System.out.println("Баланс: " + balance);
    }


    public void showInfo() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Balance: " + balance);
    }

    public ArrayList<Ticket> tickets = new ArrayList<>();

    public ArrayList<Ticket> getTickets() {
        return tickets;
    }

    public void setTickets(ArrayList<Ticket> ticket) {
        this.tickets = ticket;


    }
}

