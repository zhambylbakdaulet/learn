package Projectnumber3;


public class Session {
    //поля
    private Movie movie;
    private String startTime;
    private int totalSeats;
    private int bookedSeatsCount;
    private int nextTicketId;
    private boolean ticket;

    //констуруктор
    public Session(Movie movie, String startTime, int totalSeats, int bookedSeatsCount, int nextTicketId) {
        this.movie = movie;
        this.startTime = startTime;
        this.bookedSeatsCount = bookedSeatsCount;
        this.nextTicketId = nextTicketId;
        this.totalSeats = totalSeats;
    }

    public int bookedSeatsCount() {
        return bookedSeatsCount;
    }

    public Movie getMovie() {
        return this.movie;
    }


    public int nextTicketId() {
        return nextTicketId;
    }

    public String getStartTime() {
        return startTime;
    }

    public int getTotalSeats() {
        return totalSeats;
    }


    public int availableSeats() {
        return this.totalSeats - this.bookedSeatsCount;
    }


    public boolean canBook() {
        return this.availableSeats() > 0;
    }

    public Ticket bookSeatsCount(User currentUser, double paidAmount) {

        if (this.availableSeats() <= 0) {
            return null;
        }
        double price = movie.getBasePrice();

        bookedSeatsCount++;

        double discount = currentUser.getDiscountPercent();
        return new Ticket(
                nextTicketId++,
                this.movie,
                this.startTime,
                paidAmount,
                currentUser.getName(),
                discount
        );

    }


    public boolean cancelBookSeats(User currentUser) {
        double price = this.movie.getBasePrice();
        currentUser.setBalance(currentUser.getBalance() + price);
        bookedSeatsCount--;
        return true;

    }


    public void showSession() {

        System.out.println("1. " + movie.getTitle() + " " + startTime + " " + availableSeats() + " места");
    }

    public void setTicket(boolean ticket) {
        this.ticket = ticket;
    }
}





