import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class ExamTask extends Task {

    private LocalDate examDate;
    private String location;
    private String requirements;
    private int maxScore;

    public ExamTask(String name, String content, String examDate, String filter) {
        super(name, content, filter);
        
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        try {
            this.examDate = LocalDate.parse(examDate, formatter);
        } catch (DateTimeParseException e) {
            System.out.println("Invalid date format: use dd/MM/yyyy");
            System.out.println("Error: " + e);
        }

        this.taskType = "exam";
    }

    public ExamTask(String name, String content, String examDate) {
        this(name, content, examDate, "none");
    }

    public LocalDate getExamDate() {
        return examDate;
    }

    public String getExamDateAsString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String formattedDate = examDate.format(formatter);
        return formattedDate;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public void setRequirements(String requirements) {
        this.requirements = requirements;
    }

    public void setMaxScore(int maxScore) {
        this.maxScore = maxScore;
    }

    public String getDetails() {
        String loc;
        String req;
        String ms;

        if (location != null) {
            loc = location;
        } else {
            loc = "To be announced.";
        }

        if (requirements != null) {
            req = requirements;
        } else {
            req = "No requirements.";
        }

        if (maxScore > 0) {
            ms = String.valueOf(maxScore);
        } else {
            ms = "To be announced.";
        }

        String details = String.format("Location: %s\nRequirements: %s\nMaximum Score: %s", loc, req, ms);
        return details;
    }
}