package API_Basic;


import java.util.Scanner;


public class String2nd {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String str = input.nextLine();

        int left = 0;
        int right = str.length() - 1;


        boolean isPolinrome = true;
        while (left < right) {
            if (str.charAt(left) != str.charAt(right)) {
                
                System.out.println(false);
                break;
            }
            left++;
            right--;
        }

        System.out.println("Find polindrom: " + isPolinrome);
        }
    }









