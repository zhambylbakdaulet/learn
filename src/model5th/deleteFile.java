package model5th;

import java.io.File;
import java.util.Scanner;

public class deleteFile {
    public static void main(String args[]) {
        File file = new File("users.txt");
         try {
             if(file.delete()) {
                 System.out.println("File Deleted Successfully" +  file.getAbsolutePath());
             }else{
              System.out.println("File Not Deleted");
             }

         }catch(Exception e) {
             System.out.println(e);


         }
    }
}
