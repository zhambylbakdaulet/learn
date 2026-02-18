package whileTasks;

import java.util.Scanner;

public class Soonretake4th {
    public static void main(String[] args) {


        int i = 1;

        while (i < 30) {
            i++;
            if (((i % 2) != 0) || ((i % 10) == 0)) {
                continue;
            } else if (i > 10 ) {
                break;
            }
            System.out.println(i);
        }
    }
}
