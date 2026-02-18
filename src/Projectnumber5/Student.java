package Projectnumber5;

import java.time.LocalDate;


public class Student {

    String name;
    int age;
    double grade;
    LocalDate startTime;


    public Student(String name, int age, double grade) {
        this.name = name;
        this.age = age;
        this.grade = grade;
        this.startTime = LocalDate.now();

    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", grade=" + grade +
                ", startTime=" + startTime +
                '}';
    }

    public String getName() {
        return name;
    }
}
