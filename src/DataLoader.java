import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class DataLoader {
    private static String coursesFileName;
    private static String requirementsFileName;
    private static Course[] courses;
    private static Requirement[] requirements;
    public static void loadData(String coursesFileName, String requirementsFileName) throws IOException {
        DataLoader.coursesFileName = coursesFileName;
        DataLoader.requirementsFileName = requirementsFileName;
        System.out.println("Welcome from DataLoader!");
        List<String> courseLines = parseFile(coursesFileName);
        courses = new Course[courseLines.size()];
        for (int i = 0; i < courseLines.size(); i++) {
          courses[i] = parseCourse(courseLines.get(i));
        }
    }
    public static List<String> parseFile(String filename) throws IOException {
        Path filePath = Path.of(filename);
        List<String> lines = Files.readAllLines(filePath);
        return lines;
    }
    public static Course parseCourse(String line) {
        String[] fields = line.split("\\|", -1);
        for (int i = 0; i < fields.length; i++) {
            fields[i] = fields[i].trim();
        }
        String id = fields[0];
        String name = fields[1];
        int credits = Integer.parseInt(fields[2]);
        String[] degreeRequirements;
        if (fields[3].equals("NONE")) {
            degreeRequirements = new String[0];
        } else {
            degreeRequirements = fields[3].split(",");
        }
        String[] prerequisites;
        if (fields[4].isEmpty()) {
            prerequisites = new String[0];
        } else {
            prerequisites = fields[4].split(",");
        }
        Course newCourse = new Course(id, name, credits, degreeRequirements, prerequisites);
        return newCourse;
    }
    public static Requirement parseRequirement(String line) {
        String[] fields = line.split("\\", -1);
        for (int i = 0; i < fields.length; i++) {
            fields[i] = fields[i].trim();
        }
        String type = fields[0];
        String id = "";
        int quantity = 0;
        try {
            quantity = Integer.parseInt(fields[1]);
        }
        catch (Exception e) {
            quantity = 0;
            id = fields[1];
        }
        String track = "";
        if (!fields[2].equals("NONE")) {
            track = fields[3];
        }
        return new Requirement(type, id, quantity, track);
    }

    public static Course[] getCourses() {
        return courses;
    }
    public static Requirement[] getRequirements() {
        return requirements;
    }
}
