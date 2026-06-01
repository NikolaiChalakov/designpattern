package Strategy;

public class RunAndJumpStrategy implements  IArrivalStrategy {
    @Override
    public void arrive(String studentName) {
        System.out.println(studentName +  " пристига в университета с тичане и подскачане.");
    }
}
