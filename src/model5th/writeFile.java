package model5th;
import Projectnumber4.Student;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import  java.util.Scanner;


public class writeFile {

    public static void main(String[] args) {

        ArrayList<String> users = new ArrayList<>();
        users.add("Ali");
        users.add("Dana");
        users.add("Askhat");

        File file = new File("users.txt");

        try {
            if (!file.exists()) {
                file.createNewFile();
            }

            try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
                for (String user : users) {
                    writer.write(user);
                    writer.newLine();
                }
            }

            System.out.println("Пользователи успешно сохранены");

        }catch (IOException e) {
            e.printStackTrace();
        }
    }
}

