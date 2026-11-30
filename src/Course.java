/*
 * This class represents a single course to be taken. Its data is populated via DataLoader and it gets packaged into Terms
 * by Scheduler.
 */

public class Course {
    private String id;
    private String name;
    private String[] prerequisites;
    private int credits;
    private String[] degreeRequirements;
    private int height;
    private boolean completed; //This field tracks whether the course has been put into a term yet
    private boolean asked = false;
    public Course (String id, String name, int credits, String[] degreeRequirements, String[] prerequisites) {
        this.id = id;
        this.name = name;
        this.prerequisites = prerequisites;
        this.credits = credits;
        this.degreeRequirements = degreeRequirements;
        this.height = 1; //Courses start with a height of 1 for Scheduler's height algorithm
        this.completed = false;
    }
    public int getHeight() {
      return height;
    }
    public void setHeight(int height) {
      this.height = height;
    }
    public String getName() {
      return name;
    }
    public String getId() {
      return id;
    }
    public int getCredits() {
      return credits;
    }
    public String[] getPrerequisites() {
      return prerequisites;
    }
    public boolean getCompleted() {
      return completed;
    }
    public void complete() {
      completed = true;
    }
    public String toString() { //toString() method use for console output
      String output = "" + id + " | " + name + " | " + credits + " credits";
      return output;
    }
    public void setAsked(boolean asked) {
      this.asked = asked;
    }
    public boolean getAsked() {
      return asked;
    }
}
