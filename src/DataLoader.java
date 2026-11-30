import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class DataLoader {
    private static String coursesFileName;
    private static Course[] courses;
    public static void loadData(String coursesFileName) throws IOException {
        DataLoader.coursesFileName = coursesFileName;
        List<String> courseLines = parseFile(coursesFileName); //Parses the file into lines
        courses = new Course[courseLines.size()];
        for (int i = 0; i < courseLines.size(); i++) { //Parses each line of the file into courses
          courses[i] = parseCourse(courseLines.get(i));
        }
    }
    public static List<String> parseFile(String filename) throws IOException {
        Path filePath = Path.of(filename);
        List<String> lines = Files.readAllLines(filePath);
        return lines;
    }
    //Courses are in the format "id | name | credits | degree requirement | prerequisite1,prerequisite2"
    public static Course parseCourse(String line) {
        String[] fields = line.split("\\|", -1); //Splits each line with the | symbol into a String array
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
            prerequisites = fields[4].split(","); //Splits the prerequisite string into an array using commas
        }
        Course newCourse = new Course(id, name, credits, degreeRequirements, prerequisites);
        return newCourse;
    }
    public static Course[] getCourses() {
        return courses;
    }
}
