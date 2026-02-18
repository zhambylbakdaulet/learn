package model5th;

import java.io.File;
import java.io.IOException;

public class createFile {
     public static void main(String[] args) {
         try{
             File student = new File(" Users.txt");
             File faculty = new File("C:\\Users\\Bakdaulet\\Desktop\\faculty.txt");
             if(student.createNewFile()){
                 System.out.println("File created" + student.getName());
                 System.out.println("File created " + faculty.getName());
             }else {
                 System.out.println("File already exists" + student.getName());
             }

         }catch(IOException e){
             System.out.println("Error" );
             e.printStackTrace();
         }
     }

}
