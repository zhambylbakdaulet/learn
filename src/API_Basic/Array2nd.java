package API_Basic;

import java.util.Arrays;

public class Array2nd {
    public static void main(String[] args) {
        int[] arr = {25, 32, 52, 2, 45, 12, 8, 93, 53, 100};

        findAverage(arr);
        findMax(arr);
//        sortArray(arr);
        findMin(arr);
    }

    public static void findMin(int[] arr) {
        int min = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i];

            }
        }
        System.out.println("Minimum number is: " + min);
    }

    public static void findMax(int[] arr) {
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        System.out.println("Maximum number is: " + max);

    }

    public static void findAverage(int[] arr) {
        double sum = 0.0;
        for (int num : arr) {
            sum += num;
        }
        double average = sum / arr.length;
        System.out.println("Average number is: " + average);
    }

    public static void sortArray(int[] arr) {
        Arrays.sort(arr);

        System.out.println(Arrays.toString(arr));
    }
}






