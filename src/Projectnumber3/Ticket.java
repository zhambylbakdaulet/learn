package Projectnumber3;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;


public class Ticket {
    private  int ticketId;
    private Movie movie;
    private String startTime;
    private double pricePaid;
    private String buyerName;


    public Ticket(int ticketId, Movie movie, String startTime, double pricePaid, String buyerName, double discount) {
        this.ticketId = ticketId;
        this.movie = movie;
        this.startTime = startTime;
        this.pricePaid = pricePaid;
        this.buyerName = buyerName;
        generateTicketId();

    }



    public int getTicketId() {
        return ticketId ;

    }

    public void generateTicketId() {
        Random rand = new Random();
        this.ticketId = rand.nextInt(900) + 100;
    }




    public void setTicketId(int ticketId) {
        this.ticketId = ticketId;
    }


    public void getTicketList() {
        return;
    }

    public Movie getMovie() {
        return movie;
    }

    public void  setMovie(Movie movie) {
        this.movie = movie;
    }

    public String getStartTime() {
        return startTime;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public double getPricePaid() {
        return pricePaid;
    }

    public void setPricePaid(double pricePaid) {
        this.pricePaid = pricePaid;
    }

    public String getBuyerName() {
        return buyerName;
    }

    @Override
    public String toString() {
        return "ID: " + ticketId + " | " + movie.getTitle() + " | Price: ₸" + pricePaid + " | Time: " + startTime;
    }







    public void showInfo(double vipDiscount) {
        System.out.println("Ticket ID: " + ticketId);
        System.out.println("Movie: " + movie.getTitle());
        System.out.println("Start Time: " + startTime);

        if (vipDiscount > 0) {
            System.out.println("Price Paid:" + pricePaid + "  -" + vipDiscount * 100 + "%  со скидкой");
        } else {
            System.out.println("Price Paid: " + pricePaid);
        }
        System.out.println("Buyer Name: " + buyerName);
    }
}


