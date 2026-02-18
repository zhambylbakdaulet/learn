package OOP.Encapsulation;


public class Account {
     private int balance;

     public Account(int balance) {

         this.balance = balance;
     }

     public int getBalance() {

         return balance;
    }
    void depositMoney(int amount) {
        System.out.println("Введите сумму: ");
        balance = balance + amount;
        System.out.println("Пополнено: " + amount);
        System.out.println("Баланс: " + balance);
    }
   void withdrawMoney(int amount) {

        System.out.println("Введите сумму: ");
        if (amount > balance) {
            System.out.println("Недостаточно средств");
        } else if (amount > 10000) {
            System.out.println("Больше 10000 нельзя снять");
        } else {

            balance = balance - amount;
            System.out.println("Вы сняли: " + amount);
            System.out.println("Баланс: " + balance);
        }

    }
}


