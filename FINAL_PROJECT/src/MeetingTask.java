import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class MeetingTask extends Task {

    private String location;
    private LocalTime time;
    private String participants;
    private String agenda;

    public MeetingTask(String name, String content, String filter, String location, String time) {
        super(name, content, filter);

        this.location = location;

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");
        try {
            this.time = LocalTime.parse(time, formatter);
        } 
        catch (DateTimeParseException e) {
            System.out.println("Invalid time format: use HH:mm");
            System.out.println("Error: " + e);
        }

        this.taskType = "meeting";
    }

    public MeetingTask(String name, String content, String location, String time) {
        this(name, content, "none", location, time);
    }

    public String getLocation() {
        return location;
    }

    public String getTimeAsString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");
        return time.format(formatter);
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public void setParticipants(String participants) {
        this.participants = participants;
    }

    public void setAgenda(String agenda) {
        this.agenda = agenda;
    }

    public String getDetails() {
        String loc;
        String t;
        String part;
        String ag;

        if (location != null) {
            loc = location;
        } else {
            loc = "To be announced.";
        }

        if (time != null) {
            t = getTimeAsString();
        } else {
            t = "To be announced.";
        }

        if (participants != null) {
            part = participants;
        } else {
            part = "No participants specified.";
        }

        if (agenda != null) {
            ag = agenda;
        } else {
            ag = "No agenda provided.";
        }

        String details = String.format(
                "Location: %s\nTime: %s\nParticipants: %s\nAgenda: %s",
                loc, t, part, ag);

        return details;
    }
}