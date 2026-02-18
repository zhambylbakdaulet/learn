package OOP.Encapsulation;

public class AccontManage {
    public static void main(String[] args) {
        Account account = new Account(10000);
        account.depositMoney(5000);
        account.withdrawMoney(4000);
        account.depositMoney(3000);

        System.out.println(account.getBalance());



    }
}
