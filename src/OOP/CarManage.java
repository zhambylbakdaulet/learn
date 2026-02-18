package OOP;

public class CarManage {
    public  static void main(String[] args) {
        Car carManage1 = new Car();
        carManage1.mark = "Toyota";
        carManage1.year = 2025;
        carManage1.manufacture = "Toyota Motor Corporation";
        carManage1.coutry = "Japan";
        carManage1.horsePower = 200;
        carManage1.infoToyota();

        Car carManage2 = new Car("Mersedes", 2019, "Mercedes-Benz Group AG", "Germany", 300);
        carManage2.infoMers();

        Car carManage3 = new Car();
        carManage3.infoChangan();





    }
}
