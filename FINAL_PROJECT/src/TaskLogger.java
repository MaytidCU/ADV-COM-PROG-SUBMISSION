public class TaskLogger extends TaskObserver {

    public TaskLogger(String name) {
        super(name);
    }

    @Override
    public void update(Task subject, String message) {
        System.out.println("[" + getName() + "] " + message);
        System.out.println("    Subject: " + subject.getName() + " (type=" + subject.getTaskType() + ")");
    }
}