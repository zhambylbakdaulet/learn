//byte:
//int: only real number
//long:

//String:

//boolean: true and false

//char:symbol

//1st
//public class basic {
//
//    public static void main(String[] args) {
//        int age = 54;
//        String name = "bakdaulet";
//        boolean isStudent = true;
//        double height = 175.8;
//
//
//        System.out.println("student name: " + name + ", student age: " + age + ", student height: " + height);
//
//    }
//}

//2nd

//import java.util.Scanner;
//
//public class basic {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        int j = 6;
//        j += 5;
//
//        System.out.println(j);
//
//
//        System.out.println("Enter a:");
//        int number1 = sc.nextInt();
//        System.out.println("Enter b:");
//        int number2 = sc.nextInt();
//
//        int perimeter = (number1 + number2) * 2;
//        int audan = number1 * number2;
//        System.out.println("P : " + perimeter);
//        System.out.println("A : " + audan);
//
//    }
//}


//import java.util.Scanner;
//

import java.util.Scanner;

/// /3rd
//public class basic {
//    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//        System.out.println("enter age: ");
//        int age = input.nextInt();
//        age += 5;
//
//        input.nextLine();
//
//        System.out.println("enter a name: ");
//        String names = input.nextLine();
//
//
//        System.out.println("Привет " + names + " Через 5 лет тебя будет " + age);
//
//
//    }
//}

//4th 1
public class Basic {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int i = sc.nextInt();

        if (i > 0) {
            System.out.println("positive");
        } else if (i < 0) {
            System.out.println("negative");
        } else {
            System.out.println("zero");
        }
    }
}

//4th 2
//public class basic {
//    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//        int i = input.nextInt();
//
//        System.out.println((i % 2 == 0) ? "Even" : "Odd");
//
//
//        if (isOddOrEven) {
//            System.out.println("чётное");
//        } else {
//            System.out.println("нечётное");
//        }

//    }
//}
//




