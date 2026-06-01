package Decorator;

import Factory.ITask;

public class BasicStudent extends Student{
    public BasicStudent(String name,ITask task) {
        this.name = name;
        this.task = task; }

    @Override
    public void performExam() {
        task.execute();
    }
}
