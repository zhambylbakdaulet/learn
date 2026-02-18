package Projectnumber3;



public class MovieManage {
    public static void main(String[] args) {
        Movie movie = new Movie("Жездуха Кореяда (2025)", 110, 16, 2000.0);
        movie.showInfo();

        Movie movie1 = new Movie("Капитан Байтасов (2025)", 115, 18, 2200.0);
        movie1.showInfo();

        Movie movie2 = new Movie("Бақыт құшағында (2025)", 96, 12, 1600);
        movie2.showInfo();

        Movie movie3 = new Movie("Ауру (2025)", 120, 21, 2500.0);
        movie3.showInfo();
    }
}
