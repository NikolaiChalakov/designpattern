import Decorator.*;
import Factory.*;
import Singleton.University;
import Strategy.*;

public class Main {
    public static void main(String[] args) {
        University uni = University.getInstance();


        ITask task1 = TaskFactory.createTask("вундеркинд");
        Student s1 = new FastWriting(new BasicStudent("Иван",task1));
        s1.setArrivalStrategy(new RunAndJumpStrategy());


        ITask task2 = TaskFactory.createTask("фитнес маниак");
        Student s2 = new Telepathy(new BasicStudent("Петър",task2));
        s2.setArrivalStrategy(new TeleportationStrategy());

        ITask task3 = TaskFactory.createTask("калитко");
        Student s3 = new SuperConcentration(new BasicStudent("Сашо",task3));
        s3.setArrivalStrategy(new BusSleepStrategy());


        uni.registerStudent(s1);
        uni.registerStudent(s2);
        uni.registerStudent(s3);


        System.out.println("--- Начало на деня в университета ---");

        uni.getStudents().forEach(s -> s.getArrivalStrategy().arrive(s.getName()));


        uni.conductExam();
    }
}