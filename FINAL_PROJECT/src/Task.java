import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public abstract class Task implements Serializable {

    private static final long serialVersionUID = -2322612594397435934L;

    private final String name;
    private final String content;
    protected String taskType;
    private final String filter;
    private final List<TaskObserver> observers = new ArrayList<>();

    public Task(String name, String content, String filter) {
        this.name = name;
        this.content = content;
        this.filter = filter;
        this.taskType = "default";
    }

    public Task(String name, String content) {
        this(name, content, "none");
    }

    public String getName() {
        return name;
    }

    public String getContent() {
        return content;
    }

    public String getTaskType() {
        return taskType;
    }

    public String getFilter() {
        return filter;
    }

    public void addObserver(TaskObserver observer) {
        if (!observers.contains(observer)) {
            observers.add(observer);
        }
    }

    public void removeObserver(TaskObserver observer) {
        observers.remove(observer);
    }

    public void notifyObservers(String message) {
        for (TaskObserver o : observers) {
            o.update(this, message);
        }
    }
}
