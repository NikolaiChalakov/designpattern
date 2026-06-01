package Decorator;

public class FastWriting extends StudentDecorator{
    public FastWriting(Student s) { super(s); }
    public void performExam() {
        student.performExam();
        System.out.println(student.getName() + " използва суперсила: Бързопис!");
    }
}
