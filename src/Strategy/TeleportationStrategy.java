package Strategy;

public class TeleportationStrategy implements  IArrivalStrategy{
    @Override
    public void arrive(String studentName) {
        System.out.println(studentName + " се телепортира директно в изпитната зала.");
    }
}

