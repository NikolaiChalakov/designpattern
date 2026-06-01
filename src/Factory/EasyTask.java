package Factory;

public class EasyTask implements ITask{
    @Override
    public void execute() {
        System.out.println("Решаване на лесна задача...");
    }
}
