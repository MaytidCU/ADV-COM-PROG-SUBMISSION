import java.util.ArrayList;
import java.util.List;

public class ProjectTask extends Task {

    private final List<String> milestones = new ArrayList<>();
    private double progress;

    

    public ProjectTask(String name, String content, String filter) {
        super(name, content, filter);
        this.progress = 0.0;
        this.taskType = "project";
    }

    public ProjectTask(String name, String content) {
        this(name, content, "none");
    }

    public void addMilestone(String milestone) {
        System.out.println("addMilestone Called");
        if (!milestones.contains(milestone)) {
            System.out.println("addMilestone Condition Met");
            milestones.add(milestone);
            notifyObservers("Milestone '" + milestone + "' has been added to project " + getName() + ".");
            System.out.println("Milestone '" + milestone + "' has been added to project " + getName() + ".");
        }
    }

    public List<String> getMilestones() {
        return List.copyOf(milestones);
    }

    public void setProgress(double progress) {
        if (progress >= 0 && progress <= 100) {
            this.progress = progress;

            notifyObservers("Project '" + getName() + "' progress updated to " + progress + "%.");
        } else {
            System.out.println("Progress must be between 0 and 100%.");
        }
    }

    public double getProgress() {
        return progress;
    }

    public void displayDetails() {
        System.out.println("Progress: " + progress + "%");
        System.out.println("Milestones: " + milestones);
    }
}