import java.io.*;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class TaskManager {
    private static TaskManager taskManager;
    private Set<Task> tasks = new HashSet<>();

    public static TaskManager getTaskManager() throws InvalidTaskManagerException {
        if (taskManager != null)
            return taskManager;
        throw new InvalidTaskManagerException("No task manager found.");
    }

    public static void setTaskManager() {
        taskManager = new TaskManager();
    }

    public void save(String fileName) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fileName))) {
            oos.writeObject(tasks);
            System.out.println("Saved to: " + fileName);
        } catch (IOException e) {
            System.out.println(e);
        }
    }

    public void load(String fileName, boolean append) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fileName))) {
            Object obj = ois.readObject();
            if (obj instanceof Set) { // ← removed <?> s
                Set<?> s = (Set<?>) obj; // ← explicit cast
                Set<Task> loadedSet = new HashSet<>();
                for (Object item : s) {
                    if (item instanceof Task it) { // ← removed 'task'
                        loadedSet.add(it); // ← explicit cast
                    }
                }

                if (append) {
                    tasks.addAll(loadedSet);
                } else {
                    tasks = loadedSet;
                }
            } else {
                System.out.println("File contains non-set objects.");
            }
        } catch (IOException | ClassNotFoundException e) {
            System.out.println(e);
        }
    }

    public void load(String fileName) {
        this.load(fileName, false);
    }

    public void addTasks(Task[] tasks) {
        Collections.addAll(this.tasks, tasks);
    }

    public Task[] getTasks(String filter, String taskType) {
        return tasks.stream()
                .filter(t -> filter.isEmpty() || t.getFilter().equals(filter))
                .filter(t -> taskType.isEmpty() || t.getTaskType().equals(taskType))
                .toArray(Task[]::new);
    }

    public Task[] getAllTasks() {
        return this.getTasks("", "");
    }

    public Task[] getTasksByFilter(String filter) {
        return this.getTasks(filter, "");
    }

    public Task[] getTasksByType(String taskType) {
        return this.getTasks("", taskType);
    }

    public Task getTask(String taskName) {
        for (Task t : tasks) {
            if (t.getName().equals(taskName)) {
                return t;
            }
        }
        return null;
    }

    public void completeTask(String taskName) {
        tasks.removeIf(t -> t.getName().equals(taskName));
    }
}