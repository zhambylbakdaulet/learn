package OOP.Encapsulation;

import OOP.Person;

class Student extends Person {
    private String name;
    private int grade;

    public String getName() {
        System.out.println("Student getName: " + name);
        return name;
    }
    void setName(String name) {
        System.out.println("Student setName: " + name);
        this.name = name;
    }

    public int getGrade() {
        System.out.println("Student getGrade: " + grade);
        return grade;
    }

    public void setGrade(int grade) {
        System.out.println("Student setGrade: " + grade);
        this.grade = grade;
    }
}