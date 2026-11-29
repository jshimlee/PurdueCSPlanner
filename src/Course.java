public class Course {
    String id;
    String name;
    String[] prerequisites;
    int credits;
    String[] degreeRequirements;
    public Course (String id, String name, int credits, String[] degreeRequirements, String[] prerequisites) {
        this.id = id;
        this.name = name;
        this.prerequisites = prerequisites;
        this.credits = credits;
        this.degreeRequirements = degreeRequirements;
    }
}