package model5th;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.Scanner;

public class readFile {
    public static void main(String[] args) {
        File file = new File("users.txt");
        try(Scanner sc = new Scanner(file)){
           while(sc.hasNextLine()){
               String line = sc.nextLine();
               System.out.println(line);
           }

        }catch(FileNotFoundException e){
        System.out.println("File Not Found " +  e.getMessage());
    }
    }
}
