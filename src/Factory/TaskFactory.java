package Factory;

public class TaskFactory {
    public static ITask createTask(String studentType) {
        if (studentType == null) return null;

        return switch (studentType.toLowerCase()) {
            case "вундеркинд" -> new FunnyTask();
            case "фитнес маниак" -> new IncomprehensibleTask();
            case "калитко" -> new EasyTask();
            default -> throw new IllegalArgumentException("Непознат тип студент");
        };
    }
}
