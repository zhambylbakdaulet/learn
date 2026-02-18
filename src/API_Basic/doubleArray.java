package API_Basic;

import java.util.Arrays;

public class doubleArray {
    public static void main(String[] args) {
        int[][] arr = new int[3][3];


        createArray(arr);
        findSum(arr);
        evenNumber(arr);
    }

    public static void createArray(int[][] arr) {

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                arr[i][j] = (int) (Math.random() * 10);
            }
        }
        for (int[] row : arr) {

            System.out.println(Arrays.toString(row));
        }
    }

    public static void findSum(int[][] arr) {

        for (int row = 0; row < arr.length; row++) {
            int sumRow = 0;
            int sumCol = 0;
            for (int col = 0; col < arr[row].length; col++) {

                sumRow += arr[row][col];
                sumCol += arr[col][row];

            }
            System.out.println("Sum is row: " + sumRow);
            System.out.println("Sum is column: " + sumCol);

        }
    }


    public static void evenNumber(int[][] arr) {
        int count = 0;
        for (int i = 0; i < arr.length; i++) {

            for (int j = 0; j < arr[i].length; j++) {

                if (arr[i][j] % 2 == 0) {
//                    System.out.println("Even number is: " + arr[i][j]);
                    count++;
                }

            }

        }
        System.out.println("Even count is: " + count);
    }


}
