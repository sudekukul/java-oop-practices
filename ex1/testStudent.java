package example;

import java.util.ArrayList;

public class testStudent {

    private static ArrayList<Student> getPassingStudents(ArrayList<Student> students) {
        ArrayList<Student> passingStudents = new ArrayList<>();
        for (Student student : students) {
            if (student.getAverage() >= 60.0) {
                passingStudents.add(student);
            }
        }
        return passingStudents;
    }

    public static void main(String[] args) {
        ArrayList<Student> students = new ArrayList<>();
        students.add(new Student("Ali", 75.0));
        students.add(new Student("Zeynep", 52.5));
        students.add(new Student("Mert", 60.0));
        students.add(new Student("Deniz", 88.0));

        ArrayList<Student> passingStudents = getPassingStudents(students);

        System.out.println("Passed");
        for (Student student : passingStudents) {
            System.out.println(student);
        }

    }

}
