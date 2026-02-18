package OOP.Encapsulation;

public class StudentObjects {
    public static void main(String[] args) {

        Student studentName = new Student();
        studentName.setName("Lily");
        System.out.println("Student name: " + studentName.getName());

        Student studentGrade = new Student();
        studentGrade.setGrade(90);
        System.out.println("Student grade: " + studentGrade.getGrade());






    }
}
