package Projectnumber3;




import java.time.LocalTime;

public class SessionManage {
    public static void main(String[] args) {
        Movie movie = new Movie("Жездуха  (2025)", 110, 16, 2000.0);
        Movie movie1 = new Movie("Капитан Байтасов (2025)", 115, 18, 2200.0);
        Movie movie2 = new Movie("Бақыт құшағында (2025)", 96, 12, 1600);
        Movie movie3 = new Movie("Ауру (2025)", 120, 21, 2500.0);



        Session session = new Session(movie, LocalTime.parse("10:15:30").toString(), 1 , 6, 5);
        session.showSession();

        Session session1 = new Session(movie1, LocalTime.parse("10:15:30").toString(), 50, 1 , 5);
        session1.showSession();

        Session session2 = new Session(movie2, LocalTime.parse("10:15:30").toString(), 50, 1 , 5);
        session2.showSession();

        Session session3 = new Session(movie3, LocalTime.parse("10:15:30").toString(), 50, 1 , 5);
        session3.showSession();










    }
}
