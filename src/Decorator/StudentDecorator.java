package Decorator;

abstract class StudentDecorator extends Student {
    protected Student student;

    public StudentDecorator(Student student) {
        this.student = student;

        this.task = student.getTask();
        this.name = student.getName();
        this.arrivalStrategy = student.getArrivalStrategy();
    }
}
