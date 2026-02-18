package Projectnumber5;


import java.io.*;
import java.nio.file.Files;
import java.time.LocalDate;
import java.util.*;

public class studentSystempro {
    
        static Scanner input = new Scanner(System.in);
    static ArrayList<Student> students = new ArrayList<>();
//    static HashSet<String> groups = new HashSet<>();

    static HashMap<String, ArrayList<Student>> groups = new HashMap<>();


    public static void main(String[] args) {
        menu();

    }

    public static void menu() {
        while (true) {
            System.out.println("1. Добавить студента");
            System.out.println("2. Список студентов");
            System.out.println("3. Найти по имену");
            System.out.println("4. Добавить группу");
            System.out.println("5. Добавить студента в группу");
            System.out.println("6. Показать группу");
            System.out.println("7. Студента старше N");
            System.out.println("8. Средняя оценка");
            System.out.println("9. Выход");

            switch (input.nextInt()) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    listStudent();
                    break;
                case 3:
                    findStudent();
                    break;
                case 4:
                    addGroup();
                    break;
                case 5:
                    addwithGroup();
                    break;
                case 6:
                    showGroup();
                    break;
                case 7:
                    showbyAge();
                    break;
                case 8:
                    gpaStudent();
                    break;
                case 9:
                    System.out.println("Спасибо за использования!!!");
                    return;


            }
        }
    }


    public static void addStudent() {
        File file = new File("students.txt");
        try {

            System.out.print("Add student fullname: ");
            String name = input.next();
            input.nextLine();


            System.out.print("Add student age: ");
            int age = input.nextInt();
            input.nextLine();


            System.out.println("Add student grade: ");
            int grade = input.nextInt();
            input.nextLine();



            LocalDate date = LocalDate.now();

            students.add(new Student(name, age, grade));

            try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
                for(Student stu : students) {
                    writer.write(stu.toString());
                    writer.newLine();
                }
            }

            System.out.println("Student added successfully!");
            file.createNewFile();



        }catch (Exception e){
            System.out.println("Error");
            e.printStackTrace();
        }




//
//        for (Student student : students) {
//            System.out.println(student);
//        }
    }


    public static void listStudent() {
        File file = new File("students.txt");
        System.out.println("Student list:");
//        for (Student student : students) {
//            System.out.println(student);
            try (Scanner sc = new Scanner(file)) {

                while (sc.hasNextLine()) {
                    String line = sc.nextLine();
                    System.out.println(line + ".txt");
                }

            } catch (FileNotFoundException e) {
                System.out.println("File Not Found " + e.getMessage());
            }


//        }
    }



    public static void findStudent() {
        System.out.println("Fill student name:");
        String name = input.next();
        input.nextLine();

        boolean found = false;

        for (Student student : students) {
            if (name.equals(student.name)) {
                found = true;
                break;
            }
        }
        if (found) {
            System.out.println("Student " + name + " success finding!!!");
        } else {
            System.out.println("Student " + name + " not found!!!");
        }
    }


    public static void addGroup() {
        System.out.println("Введите название новой группы: ");
        String groupName = input.next();

        input.nextLine();

        if (!groups.containsKey(groupName)) {

            groups.put(groupName, new ArrayList<>());
            System.out.println(groupName + " success adding!!!");
        } else {
            System.out.println("Already group exists!!!");
        }
    }

//        groups.put(groupName, students);


    public static void addwithGroup() {

        System.out.println("List of groups:");
        for (String group : groups.keySet()) {
            System.out.println("{" +
                    "group_name='" + group + '\'' +
                    '}');
        }
        input.nextLine();

        System.out.println("Choose one group:");
        String groupName = input.next();
        if (!groups.containsKey(groupName)) {
            return;
        }
        System.out.println("List of students:");
        for (Student student : students) {
            System.out.println(student);
        }

        System.out.println("Choose one student:");
        String studentName = input.next();
        //студент тексеру бар или жоқ

        Student selected = null;
        if (!groups.containsValue(students)) {
            for (Student student : students) {
                if (student.getName().equals(studentName)) {
                    selected = student;
                    break;
                }


            }

            if (selected == null) {
                System.out.println("Student " + studentName + " not found!!!");
                return;
            }

            groups.get(groupName).add(selected);


            System.out.println("Success adding " + studentName + " to " + groupName);

        }
    }


//            }


    public static void showGroup () {
        System.out.println("List of groups:");
//            if (groups.isEmpty()) {
//                System.out.println("No groups found!!!");
//            }

        for (String group : groups.keySet()) {
            System.out.println("{" +
                    "group_name='" + group + '\'' +
                    '}');
        }

        System.out.println("Fill group name:");
        String groupFill = input.next();
        if (groups.isEmpty()) {
            System.out.println("No groups found!!!");
        }

        if (groups.containsKey(groupFill)) {
        } else if (!groups.containsValue(groupFill)) {
            System.out.println("Group " + groupFill + " not found!!!");
        }
        for (Student student : groups.get(groupFill)) {
            System.out.println(student);

        }
//            for (Student student : groups.get(groupFill)) {
//                System.out.println(student);


//            if (groups.get(groupFill).isEmpty()) {
//                System.out.println("No student exists!!!");
//
//            }
    }



//        for(Map.Entry<String, ArrayList<Student>> entry : groups.entrySet()) {
//            for(Student student : entry.getValue()) {
//                System.out.println(student);


    public static void showbyAge () {

        for (Student s : students) {
            if (s.age >= 18) {
                System.out.println(s.name + "-Gооо!!! ");
            } else {
                System.out.println(s.name + "-Nooo!!!");
            }

        }
    }

    public static void gpaStudent () {
        double sum = 0;
        for (Student s : students) {
            sum = sum + s.grade;
        }

        double avg = sum / students.size();

        System.out.println("Average gpa: " + avg);
    }
}


































