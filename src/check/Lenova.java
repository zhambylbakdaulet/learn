package check;




public class Lenova extends Laptop{
    public static void main(String[] args) {

        Lenova laptopGet = new Lenova();
        laptopGet.getName();


        Lenova laptopSet = new Lenova();
        laptopSet.setName("Lemon");
        System.out.println(laptopSet.getName());

        Lenova laptopGet1 = new Lenova();
        laptopGet1.setYear(2025);
        System.out.println(laptopGet1.getYear());






    }

}


