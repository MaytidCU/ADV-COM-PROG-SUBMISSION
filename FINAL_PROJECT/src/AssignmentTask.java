import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;

public class AssignmentTask extends Task {

    private LocalDate dueDate;
    private boolean submitted = false;

    public AssignmentTask(String name, String content, String dueDate, String filter) {
        super(name, content, filter);
        
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        try {
            this.dueDate = LocalDate.parse(dueDate, formatter);
        } catch (DateTimeParseException e) {
            System.out.println("Invalid date format: use dd/MM/yyyy");
            System.out.println("Error: " + e);
        }

        this.taskType = "assignment";
    }

    public AssignmentTask(String name, String content, String dueDate) {
        this(name, content, dueDate, "none");
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public String getDueDateAsString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String formattedDate = dueDate.format(formatter);
        return formattedDate;
    }

    public int daysUntilDue() {
        LocalDate now = LocalDate.now();
        long diff = ChronoUnit.DAYS.between(now, dueDate);

        return Integer.parseInt(Long.toString(diff));
    }

    public void submit() {
        if (submitted == false) {
            submitted = true;
        } else {
            System.out.println("Already submitted.");
        }
    }

    public void unSubmit() {
        if (submitted == true) {
            submitted = false;
        } else {
            System.out.println("Not yet submitted.");
        }
    }

    public boolean getSubmissionStatus() {
        return submitted;
    }
}