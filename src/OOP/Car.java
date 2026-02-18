package OOP;

public class Car {

    String mark;
    int year;
    String manufacture;
    String coutry;
    int horsePower;


    void infoToyota() {
        System.out.println(" " + mark + "(" + year + ") -производитель: " + manufacture + ", страна: " + coutry + ", мощность: " + horsePower + "л.с");
    }

    public Car(String mk, int y, String mf, String c, int hP) {
        this.mark = mk;
        this.year = y;
        this.manufacture = mf;
        this.coutry = c;
        this.horsePower = hP;


    }

    void infoMers() {
        System.out.println(" " + mark + "(" + year + ") - производитель: " + manufacture + ", страна: " + coutry + ", мощность: " + horsePower + "л.с");
    }

    public Car() {
        this.mark = "Changan";
        this.year = 2024;
        this.manufacture = "Changan Automobile Group";
        this.coutry = "China";
        this.horsePower = 180;

    }

    void infoChangan() {
        System.out.println(" " + mark + "(" + year + ") - производитель: " + manufacture + ", страна: " + coutry + ", мощность: " + horsePower + "л.с");
    }
}



