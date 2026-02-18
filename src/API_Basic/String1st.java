package API_Basic;


import java.util.Scanner;


public class String1st {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter symbol : ");
        String symbol = input.nextLine();

        System.out.println(symbol.length() + " count " + symbol.replace(" ", "_"));
        System.out.println(symbol.substring(1, 2));
        System.out.println(symbol.contains("bfah"));

    }
}






