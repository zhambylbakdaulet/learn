import java.util.Scanner;

public class Loop2nd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

//        while1st
//        int num;
//
//        System.out.println(" Введите числа (введите 0 для завершения)");
//
//        do {
//            System.out.print("Введите числа:");
//            num = sc.nextInt();
//            System.out.println(num);
//
//        } while (num != 0);
//
//        System.out.print("Введено 0. Программа завершена.");
//
//        sc.close();


        //break 1st
        int num = 0;
        for (int i = 1; i <= 100; i++) {
            if (((i % 7) == 0) && ((i % 2) == 0)) {

                num = i;
                break;
            }

        }
        System.out.println(num);
    }

}

    //continue2nd
//        for (int i = 1; i <= 20; i++) {
//            if (i % 3 != 0) {
//                continue;
//            }
//            System.out.println(i);
//
//
