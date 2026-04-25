public class TestCases {

    static boolean ProjectTaskInitialized = false;

    private static void listData(TaskManager tm) {
        for (Task t : tm.getAllTasks()) {
            System.out.println("Name: " + t.getName());
            System.out.println("Content: " + t.getContent());
            System.out.println("Filter: " + t.getFilter());
            System.out.println("Type: " + t.getTaskType());

            if (t instanceof ExamTask) { // ← replaced switch
                ExamTask examTask = (ExamTask) t; // ← explicit cast
                System.out.println("Exam Date: " + examTask.getExamDateAsString());
                System.out.println(examTask.getDetails());
                System.out.println("-----------------------------------------");
                examTask.setLocation("Faculty of Engineering, Building 2, Room 304");
                examTask.setRequirements("1 Calculator, 1 A4 Cheat Sheet, Student ID Card, Pens/Pencils");
                examTask.setMaxScore(50);
                System.out.println(examTask.getDetails());

            } else if (t instanceof AssignmentTask) {
                AssignmentTask assignmentTask = (AssignmentTask) t;
                System.out.println("Due Date: " + assignmentTask.getDueDateAsString());
                System.out.println("Days Until Due: " + assignmentTask.daysUntilDue() + " Days");
                System.out.println("Submitted: " + assignmentTask.getSubmissionStatus());
                System.out.println("-----------------------------------------");
                assignmentTask.submit();
                System.out.println("Submitted: " + assignmentTask.getSubmissionStatus());
                System.out.println("-----------------------------------------");
                assignmentTask.unSubmit();
                System.out.println("Submitted: " + assignmentTask.getSubmissionStatus());

            } else if (t instanceof ProjectTask) {
                ProjectTask projectTask = (ProjectTask) t;

                if (!ProjectTaskInitialized) {
                    ProjectTaskInitialized = true;
                    TaskLogger logger = new TaskLogger("Project Logger");
                    projectTask.addObserver(logger);
                    projectTask.setProgress(30);
                    projectTask.addMilestone("Completed some of the tasks");
                    projectTask.displayDetails();
                    System.out.println("-----------------------------------------");
                    projectTask.setProgress(100);
                    projectTask.addMilestone("Finished the project!");
                    projectTask.removeObserver(logger);
                } else {
                    System.out.println("Project Task " + projectTask.getName() + " has already been initialized.");
                }
                projectTask.displayDetails();
            }

            System.out.println();
        }
    }

    public static void main(String[] args) throws Exception {
        TaskManager tm = new TaskManager();
        tm.load("./lib/data.ser");

        System.out.println("Current Tasks:\n");

        listData(tm);

        tm.completeTask("t1");

        System.out.println("Completed task t1\n");
        System.out.println("Current Tasks:\n");

        listData(tm);
    }
}