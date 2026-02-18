import java.util.Scanner;

public class Loop {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

//for1st         for (int i = 100; i >= 1; i--) {
////            System.out.println(i + " ");
//
//for2nd       for (int i = 1; i < 49; i++){
//        if(i % 2 == 1){
//           System.out.print(i + " ");
//        }

//        }
//for3rd        int sum = 0;
//
//        for (int i = 0; i <= 10; i++) {
//            if (i % 2 == 0) {
//            sum += i;
//
//            }
//        }
//
//        System.out.print(sum + " ");

//while1st
        int num;

        System.out.println(" Введите числа (введите 0 для завершения)");

        do{
            System.out.print("Введите числа:");
            num = input.nextInt();

        }while(num!=0);
            System.out.print("Введено 0. Программа завершена.");

        input.close();



//break 1st
//        int num = 0;
//        for (int i = 1; i <= 100; i++) {
//            if (i % 7 == 0) {
//                num = i;
//                break;
//            }
//        }
//        System.out.println(num);
//
//
//    }
//}

//continue2nd
//        for(int i = 1; i <= 20; i++){
//            if(i % 3 == 0){
//                continue;
//
//            }
//            System.out.println(i);
//        }
    }
}