package Singleton;

import Decorator.Student;

import java.util.ArrayList;
import java.util.List;

public class University {
    private static University instance;

    private List<Student> students = new ArrayList<>();

    private University() {}

    public static University getInstance() {
        if (instance == null) {
            instance = new University();
        }
        return instance;
    }

    public void registerStudent(Student student) {
        students.add(student);
        System.out.println(student.getName() + " е успешно регистриран за контролното.");
    }

    public void conductExam() {
        System.out.println("--- Университетът обявява начало на контролното ---");
        for (Student student : students) {
            student.performExam();
        }
    }

    public List<Student> getStudents() {
        return  students;
    }
}