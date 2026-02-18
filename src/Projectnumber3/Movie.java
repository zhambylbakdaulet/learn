package Projectnumber3;


public class Movie {
    private String title;
    private int durationMinutes;
    private int ageLimit;
    private double basePrice;


    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {

        this.title = title;
    }

    public int getDurationMinutes() {

        return durationMinutes;
    }

    public void setdurationMinutes(int durationMinutes) {

        this.durationMinutes = durationMinutes;
    }

    public int getAgeLimit() {
        return ageLimit;
    }

    public void setAgeLimit(int ageLimit) {
        this.ageLimit = ageLimit;
    }


    public double getBasePrice() {

        return basePrice;
    }

    public void setBasePrice(double basePrice) {

        this.basePrice = basePrice;
    }

    public void setDurationMinutes(int durationMinutes) {

        this.durationMinutes = durationMinutes;
    }

    public Movie(String title, int durationMinutes, int ageLimit, double basePrice) {
        this.title = title;
        this.durationMinutes = durationMinutes;
        this.ageLimit = ageLimit;
        this.basePrice = basePrice;

    }

    public void showInfo() {
        System.out.println("Название: " + title +
                ", продолжительность: " + durationMinutes + " минут" +
                ", возрастное ограничение: " + ageLimit + " +" +
                ", базовая цена билета: " + basePrice + " тг");


    }

}
