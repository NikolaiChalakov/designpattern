package Decorator;

import Factory.ITask;
import Strategy.IArrivalStrategy;

public abstract class Student {
    protected ITask task;
    protected IArrivalStrategy arrivalStrategy;
    protected String name;

    public String getName() {
        return name;
    }

    public abstract void performExam();

    public ITask getTask() {
        return task;
    }

    public IArrivalStrategy getArrivalStrategy() {
        return this.arrivalStrategy;
    }
    public void setArrivalStrategy(IArrivalStrategy arrivalStrategy) {
        this.arrivalStrategy = arrivalStrategy;
    }
}
