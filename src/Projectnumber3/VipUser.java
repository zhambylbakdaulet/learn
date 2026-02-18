package Projectnumber3;



public class VipUser extends User {
    double discoutPercent;


    public VipUser(String name, int age, double balance, double discoutPercent) {
        super(name, age, balance);
        this.discoutPercent = discoutPercent;
//       System.out.println("discoutPercent: "  + discoutPercent);
    }

    @Override
    public double pay(double originalAmount) {
        double finalPrice = (originalAmount - (originalAmount * discoutPercent));

        return super.pay(finalPrice);
    }

    public  double getDiscoutPercent() {
        return discoutPercent;
    }
//
//    public void setDiscoutPercent(double discoutPercent) {
//        this.discoutPercent = discoutPercent;
//    }

}
