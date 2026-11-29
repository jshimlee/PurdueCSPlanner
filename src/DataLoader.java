import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class DataLoader {
    String coursesFileName;
    String requirementsFileName;
    public DataLoader(String coursesFileName, String requirementsFileName) {
        this.coursesFileName = coursesFileName;
        this.requirementsFileName = requirementsFileName;
        System.out.println("Welcome from DataLoader!");
    }
    public List<String> parseFile(String filename) throws IOException {
        Path filePath = Path.of(filename);
        List<String> lines = Files.readAllLines(filePath);
        return lines;
    }
    public Course parseCourse(String line) {
        String[] fields = line.split("\\|", -1);
        if (fields.length != 5) {
            throw new IllegalArgumentException("courses.txt line " + lineNumber);
        }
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
}