package Decorator;

public class Telepathy extends StudentDecorator{
    public Telepathy(Student s) { super(s); }
    public void performExam() {
        student.performExam();
        System.out.println(this.student.getName() + " използва суперсила: Телепатия!");
    }
}
