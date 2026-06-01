package Factory;

public class IncomprehensibleTask implements ITask{
    @Override
    public void execute() {
        System.out.println("Решаване на непонятна задача...");
    }
}
