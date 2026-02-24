public class Main {

    public static void main(String[] args) {

        // courses
        Course c1 = new Course("OOP", "Dr. Lee", 6);
        Course c2 = new Course("Discrete Math", "Dr. Liliya", 5);
        Course c3 = new Course("English", "Ms. Murey", 3);

        System.out.println("Courses");
        System.out.println(c1);
        System.out.println(c2);
        System.out.println(c3);
        // assignments
        AssignmentTask a1 = new AssignmentTask("OOP Project", c1, 10, 5);
        AssignmentTask a2 = new AssignmentTask("OOP Homework", c1, 3, 1);
        AssignmentTask a3 = new AssignmentTask("Math Exercises", c2, 4, 2);
        AssignmentTask a4 = new AssignmentTask("English Essay", c3, 2, 0);

        System.out.println("Assignment ");
        System.out.println(a1);
        System.out.println(a2);
        System.out.println(a3);
        System.out.println(a4);

        System.out.println("Urgent tesk");

        if (a1.getDaysUntilDue() <= 2 && !a1.isCompleted())
            System.out.println(a1);

        if (a2.getDaysUntilDue() <= 2 && !a2.isCompleted())
            System.out.println(a2);

        if (a3.getDaysUntilDue() <= 2 && !a3.isCompleted())
            System.out.println(a3);

        if (a4.getDaysUntilDue() <= 2 && !a4.isCompleted())
            System.out.println(a4);


        // Total remaining hours
        int totalHours = 0;

        if (!a1.isCompleted()) totalHours += a1.getEstimatedHours();
        if (!a2.isCompleted()) totalHours += a2.getEstimatedHours();
        if (!a3.isCompleted()) totalHours += a3.getEstimatedHours();
        if (!a4.isCompleted()) totalHours += a4.getEstimatedHours();

        System.out.println("Total remaining hours: " + totalHours);


        //study sessions
        StudySession s1 = new StudySession(c1, 90);
        StudySession s2 = new StudySession(c1, 120);
        StudySession s3 = new StudySession(c2, 60);
        StudySession s4 = new StudySession(c3, 30);

        System.out.println("Study session");
        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);
        System.out.println(s4);


        //study time per course
        double oopHours = s1.hours() + s2.hours();
        double mathHours = s3.hours();
        double engHours = s4.hours();

        System.out.println("Study time per course:");
        System.out.println("OOP: " + oopHours + " hours");
        System.out.println("Discrete Math: " + mathHours + " hours");
        System.out.println("English: " + engHours + " hours");
        a2.markCompleted();

        System.out.println("Completed assignment:");
        System.out.println(a2);


        // Recalculate remaining hours
        totalHours = 0;

        if (!a1.isCompleted()) totalHours += a1.getEstimatedHours();
        if (!a2.isCompleted()) totalHours += a2.getEstimatedHours();
        if (!a3.isCompleted()) totalHours += a3.getEstimatedHours();
        if (!a4.isCompleted()) totalHours += a4.getEstimatedHours();

        System.out.println("New remaining hours: " + totalHours);

    }
}


// Courses
class Course {

    private String name;
    private String instructor;
    private int credits;

    public Course(String name, String instructor, int credits) {
        this.name = name;
        this.instructor = instructor;
        this.credits = credits;
    }

    public String getName() {
        return name;
    }

    public String getInstructor() {
        return instructor;
    }

    public int getCredits() {
        return credits;
    }

    public String toString() {
        return "Course{name='" + name +
                "', instructor='" + instructor +
                "', credits=" + credits + "}";
    }
}


// Assignment
class AssignmentTask {

    private String title;
    private Course course;
    private int estimatedHours;
    private int daysUntilDue;
    private boolean completed;
    public AssignmentTask(String title, Course course, int estimatedHours, int daysUntilDue) {
        this.title = title;
        this.course = course;
        this.estimatedHours = estimatedHours;
        this.daysUntilDue = daysUntilDue;
        this.completed = false;
    }

    public String getTitle() {
        return title;
    }

    public Course getCourse() {
        return course;
    }

    public int getEstimatedHours() {
        return estimatedHours;
    }

    public int getDaysUntilDue() {
        return daysUntilDue;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void markCompleted() {
        completed = true;
    }

    public String toString() {
        return "AssignmentTask{title='" + title +
                "', course='" + course.getName() +
                "', estimatedHours=" + estimatedHours +
                ", daysUntilDue=" + daysUntilDue +
                ", completed=" + completed + "}";
    }
}
// StudySession
class StudySession {
    private Course course;
    private int minutes;
    public StudySession(Course course, int minutes) {
        this.course = course;
        this.minutes = minutes;
    }
    public Course getCourse() {
        return course;
    }
    public int getMinutes() {
        return minutes;
    }

    public double hours() {
        return minutes / 60.0;
    }

    public String toString() {
        return "StudySession{course='" +
                course.getName() +
                "', minutes=" + minutes + "}";
    }
}