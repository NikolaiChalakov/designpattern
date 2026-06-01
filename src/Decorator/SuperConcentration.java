package Decorator;

public class SuperConcentration extends StudentDecorator{
    public SuperConcentration(Student s) { super(s); }
    public void performExam() {
        student.performExam();
        System.out.println(this.student.getName() + " използва суперсила: Свръхконцентрация!");
    }
}
