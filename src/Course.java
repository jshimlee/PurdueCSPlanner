public class Course {
    private String id;
    private String name;
    private String[] prerequisites;
    private int credits;
    private String[] degreeRequirements;
    private int height;
    private boolean completed;
    public Course (String id, String name, int credits, String[] degreeRequirements, String[] prerequisites) {
        this.id = id;
        this.name = name;
        this.prerequisites = prerequisites;
        this.credits = credits;
        this.degreeRequirements = degreeRequirements;
        this.height = 1;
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
    public String toString() {
      String output = "" + id + " | " + name + " | " + credits + " credits";
      return output;
    }
}
