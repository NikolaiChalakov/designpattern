package Strategy;

public class BusSleepStrategy implements IArrivalStrategy{
    @Override
    public void arrive(String studentName) {
        System.out.println(studentName + " пристига в университета, след като се е наспал в автобуса.");
    }
}
