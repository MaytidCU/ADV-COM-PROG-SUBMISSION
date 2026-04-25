import java.io.File;
import java.util.Scanner;

public class DataHandler {

        private static final String DATA_FILE = "./lib/data.ser";
        private static final Scanner scanner = new Scanner(System.in);
        private static final TaskManager tm = new TaskManager();

        public static void main(String[] args) {
                try (scanner) {
                        new File("./lib").mkdirs();

                        if (new File(DATA_FILE).exists()) {
                                tm.load(DATA_FILE);
                                System.out.println("Loaded existing data from " + DATA_FILE);
                        }

                        System.out.println("==========================================");
                        System.out.println("        Task Manager - CLI Interface      ");
                        System.out.println("==========================================");

                        boolean running = true;
                        while (running) {
                                printMainMenu();
                                String choice = scanner.nextLine().trim();

                                switch (choice) {
                                        case "1" -> addExamTask();
                                        case "2" -> addAssignmentTask();
                                        case "3" -> addProjectTask();
                                        case "4" -> addMeetingTask();
                                        case "5" -> listTasksMenu();
                                        case "6" -> viewTaskDetailsMenu();
                                        case "7" -> editTaskMenu();
                                        case "8" -> completeTaskMenu();
                                        case "9" -> saveData();
                                        case "10" -> loadData();
                                        case "0" -> {
                                                System.out.print("Save before exiting? (y/n): ");
                                                if (scanner.nextLine().trim().equalsIgnoreCase("y")) {
                                                        saveData();
                                                        System.out.println("Saved!");
                                                }
                                                running = false;
                                        }
                                        default -> System.out.println("Invalid option. Please try again.");
                                }
                        }
                }
        }

        // ─── Main Menu ────────────────────────────────────────────────────────────

        private static void printMainMenu() {
                System.out.println("\n==========================================");
                System.out.println("  TASK MANAGER - MAIN MENU");
                System.out.println("==========================================");
                System.out.println("  --- Add Task ---");
                System.out.println("  1. Add Exam Task");
                System.out.println("  2. Add Assignment Task");
                System.out.println("  3. Add Project Task");
                System.out.println("  4. Add Meeting Task");
                System.out.println("  --- Manage Tasks ---");
                System.out.println("  5. List Tasks");
                System.out.println("  6. View Task Details");
                System.out.println("  7. Edit Task");
                System.out.println("  8. Complete / Remove Task");
                System.out.println("  --- Data ---");
                System.out.println("  9.  Save Data");
                System.out.println("  10. Load Data");
                System.out.println("  0.  Exit");
                System.out.println("==========================================");
                System.out.print("Enter your choice: ");
        }

        // ─── Add Tasks (one per type) ─────────────────────────────────────────────

        private static String[] promptCommonFields(String taskLabel) {
                System.out.println("\n--- Add " + taskLabel + " ---");
                System.out.print("Enter task name (ID): ");
                String name = scanner.nextLine().trim();
                System.out.print("Enter content/description: ");
                String content = scanner.nextLine().trim();
                System.out.print("Enter filter tag (or press Enter to skip): ");
                String filter = scanner.nextLine().trim();
                if (filter.isEmpty())
                        filter = "none";
                return new String[] { name, content, filter };
        }

        private static void addExamTask() {
                String[] common = promptCommonFields("Exam Task");
                System.out.print("Enter exam date (dd/MM/yyyy): ");
                String examDate = scanner.nextLine().trim();
                Task t = new ExamTask(common[0], common[1], examDate, common[2]);
                tm.addTasks(new Task[] { t });
                System.out.println("ExamTask '" + common[0] + "' added successfully.");
        }

        private static void addAssignmentTask() {
                String[] common = promptCommonFields("Assignment Task");
                System.out.print("Enter due date (dd/MM/yyyy): ");
                String dueDate = scanner.nextLine().trim();
                Task t = new AssignmentTask(common[0], common[1], dueDate, common[2]);
                tm.addTasks(new Task[] { t });
                System.out.println("AssignmentTask '" + common[0] + "' added successfully.");
        }

        private static void addProjectTask() {
                String[] common = promptCommonFields("Project Task");
                Task t = new ProjectTask(common[0], common[1], common[2]);
                tm.addTasks(new Task[] { t });
                System.out.println("ProjectTask '" + common[0] + "' added successfully.");
        }

        private static void addMeetingTask() {
                String[] common = promptCommonFields("Meeting Task");
                System.out.print("Enter location: ");
                String location = scanner.nextLine().trim();
                System.out.print("Enter time (HH:mm): ");
                String time = scanner.nextLine().trim();
                Task t = new MeetingTask(common[0], common[1], common[2], location, time);
                tm.addTasks(new Task[] { t });
                System.out.println("MeetingTask '" + common[0] + "' added successfully.");
        }

        // ─── List Tasks ───────────────────────────────────────────────────────────

        private static void listTasksMenu() {
                System.out.println("\n--- List Tasks ---");
                System.out.println("  1. All Tasks");
                System.out.println("  2. Filter by Type (exam / assignment / project / meeting)");
                System.out.println("  3. Filter by Tag");
                System.out.print("Select option: ");
                String choice = scanner.nextLine().trim();

                Task[] tasks = null;

                switch (choice) {
                        case "1" -> tasks = tm.getAllTasks();
                        case "2" -> {
                        System.out.print("Enter task type (exam / assignment / project / meeting): ");
                        String type = scanner.nextLine().trim().toLowerCase();
                        tasks = tm.getTasksByType(type);
                        }
                        case "3" -> {
                                System.out.print("Enter filter tag: ");
                                String tag = scanner.nextLine().trim();
                                tasks = tm.getTasksByFilter(tag);
                        }
                        default -> {
                                System.out.println("Invalid option.");
                                return;
                        }
                }

                if (tasks.length == 0) {
                        System.out.println("No tasks found.");
                } else {
                        System.out.println("\nFound " + tasks.length + " task(s):");
                        System.out.println("------------------------------------------");
                        for (Task t : tasks) {
                                System.out.printf("  [%-10s] %-15s | Filter: %-10s | %s%n",
                                                t.getTaskType(), t.getName(), t.getFilter(), t.getContent());
                        }
                        System.out.println("------------------------------------------");
                }
        }

        // ─── View Task Details ────────────────────────────────────────────────────

        private static void viewTaskDetailsMenu() {
                System.out.println("\n--- View Task Details ---");
                System.out.print("Enter task name: ");
                String name = scanner.nextLine().trim();

                Task t = tm.getTask(name);
                if (t == null) {
                        System.out.println("Task '" + name + "' not found.");
                        return;
                }

                System.out.println("\n==========================================");
                System.out.println("  Name    : " + t.getName());
                System.out.println("  Type    : " + t.getTaskType());
                System.out.println("  Filter  : " + t.getFilter());
                System.out.println("  Content : " + t.getContent());

                switch (t) {
                        case ExamTask et -> {
                                System.out.println("  Exam Date: " + et.getExamDateAsString());
                                System.out.println(et.getDetails());
                        }
                        case AssignmentTask at -> {
                                System.out.println("  Due Date      : " + at.getDueDateAsString());
                                System.out.println("  Days Until Due: " + at.daysUntilDue());
                                System.out.println("  Submitted     : " + at.getSubmissionStatus());
                        }
                        case ProjectTask pt -> {
                                System.out.println("  Progress  : " + pt.getProgress() + "%");
                                System.out.println("  Milestones: " + pt.getMilestones());
                        }
                        case MeetingTask mt -> System.out.println(mt.getDetails());
                        default -> {}
                }

                System.out.println("==========================================");
        }

        // ─── Edit Task ────────────────────────────────────────────────────────────

        private static void editTaskMenu() {
                System.out.println("\n--- Edit Task ---");
                System.out.print("Enter task name to edit: ");
                String name = scanner.nextLine().trim();

                Task t = tm.getTask(name);
                switch (t) {
                        case null -> System.out.println("Task '" + name + "' not found.");
                        case ExamTask examTask -> editExamTask(examTask);
                        case AssignmentTask assignmentTask -> editAssignmentTask(assignmentTask);
                        case ProjectTask projectTask -> editProjectTask(projectTask);
                        case MeetingTask meetingTask -> editMeetingTask(meetingTask);
                        default -> System.out.println("No editable fields for this task type.");
                }
        }

        private static void editExamTask(ExamTask et) {
                System.out.println("Editing ExamTask: " + et.getName());
                System.out.println("  1. Set Location");
                System.out.println("  2. Set Requirements");
                System.out.println("  3. Set Max Score");
                System.out.print("Choice: ");
                String c = scanner.nextLine().trim();

                switch (c) {
                        case "1" -> {
                                System.out.print("Enter location: ");
                                et.setLocation(scanner.nextLine().trim());
                                System.out.println("Location updated.");
                        }
                        case "2" -> {
                                System.out.print("Enter requirements: ");
                                et.setRequirements(scanner.nextLine().trim());
                                System.out.println("Requirements updated.");
                        }
                        case "3" -> {
                                System.out.print("Enter max score: ");
                                try {
                                        et.setMaxScore(Integer.parseInt(scanner.nextLine().trim()));
                                        System.out.println("Max score updated.");
                                } catch (NumberFormatException e) {
                                        System.out.println("Invalid number.");
                                }
                        }
                        default -> System.out.println("Invalid option.");
                }
        }

        private static void editAssignmentTask(AssignmentTask at) {
                System.out.println("Editing AssignmentTask: " + at.getName());
                System.out.println("  Current submission status: " + at.getSubmissionStatus());
                System.out.println("  1. Submit");
                System.out.println("  2. Un-Submit");
                System.out.print("Choice: ");
                String c = scanner.nextLine().trim();

                switch (c) {
                        case "1" -> at.submit();
                        case "2" -> at.unSubmit();
                        default -> System.out.println("Invalid option.");
                }
        }

        private static void editProjectTask(ProjectTask pt) {
                System.out.println("Editing ProjectTask: " + pt.getName());
                System.out.println("  1. Set Progress (current: " + pt.getProgress() + "%)");
                System.out.println("  2. Add Milestone");
                System.out.print("Choice: ");
                String c = scanner.nextLine().trim();

                switch (c) {
                        case "1" -> {
                                System.out.print("Enter progress (0-100): ");
                                try {
                                        double progress = Double.parseDouble(scanner.nextLine().trim());
                                        pt.setProgress(progress);
                                        System.out.println("Progress updated to " + progress + "%.");
                                } catch (NumberFormatException e) {
                                        System.out.println("Invalid number.");
                                }
                        }
                        case "2" -> {
                                System.out.print("Enter milestone description: ");
                                String milestone = scanner.nextLine().trim();
                                pt.addMilestone(milestone);
                        }
                        default -> System.out.println("Invalid option.");
                }
        }

        private static void editMeetingTask(MeetingTask mt) {
                System.out.println("Editing MeetingTask: " + mt.getName());
                System.out.println("  1. Set Location");
                System.out.println("  2. Set Participants");
                System.out.println("  3. Set Agenda");
                System.out.print("Choice: ");
                String c = scanner.nextLine().trim();

                switch (c) {
                        case "1" -> {
                                System.out.print("Enter location: ");
                                mt.setLocation(scanner.nextLine().trim());
                                System.out.println("Location updated.");
                        }
                        case "2" -> {
                                System.out.print("Enter participants: ");
                                mt.setParticipants(scanner.nextLine().trim());
                                System.out.println("Participants updated.");
                        }
                        case "3" -> {
                                System.out.print("Enter agenda: ");
                                mt.setAgenda(scanner.nextLine().trim());
                                System.out.println("Agenda updated.");
                        }
                        default -> System.out.println("Invalid option.");
                }
        }

        // ─── Complete Task ────────────────────────────────────────────────────────

        private static void completeTaskMenu() {
                System.out.println("\n--- Complete / Remove Task ---");
                System.out.print("Enter task name to mark as complete (removes it): ");
                String name = scanner.nextLine().trim();

                if (tm.getTask(name) == null) {
                        System.out.println("Task '" + name + "' not found.");
                        return;
                }

                System.out.print("Are you sure you want to remove '" + name + "'? (y/n): ");
                if (scanner.nextLine().trim().equalsIgnoreCase("y")) {
                        tm.completeTask(name);
                        System.out.println("Task '" + name + "' marked as complete and removed.");
                } else {
                        System.out.println("Cancelled.");
                }
        }

        // ─── Save / Load ──────────────────────────────────────────────────────────

        private static void saveData() {
                tm.save(DATA_FILE);
        }

        private static void loadData() {
                System.out.println("\n--- Load Data ---");
                System.out.print("Load file path (Enter for default '" + DATA_FILE + "'): ");
                String path = scanner.nextLine().trim();
                if (path.isEmpty())
                        path = DATA_FILE;

                System.out.print("Append to existing tasks? (y/n): ");
                boolean append = scanner.nextLine().trim().equalsIgnoreCase("y");

                tm.load(path, append);
        }
}
