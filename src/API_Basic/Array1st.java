package API_Basic;

import java.util.Arrays;
import java.util.Scanner;
import java.util.ArrayList;

public class Array1st {
    public static  void main(String args[]) {

        Scanner sc = new Scanner(System.in);
        int [] num = new int [10];
        String [] names = new String[10];
        int [] arr = {1,8,15,54,82,45,25,4,95,34};

        int x = num[0];
        num[1] = 10;

        Arrays.sort(arr);
        Arrays.toString(arr);
        System.out.println(Arrays.toString(arr));
        System.out.println("Array 2nd :" + arr[3]);
        System.out.println(Arrays.toString(names));

        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }

        for(int n: num) {
            System.out.println(n);
        }




    }

}
