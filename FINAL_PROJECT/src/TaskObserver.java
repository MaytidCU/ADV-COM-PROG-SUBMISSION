public abstract class TaskObserver {
    private final String name;

    protected TaskObserver(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract void update(Task subject, String message);
}