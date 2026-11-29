import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to PurdueCSPlanner!");
        try {
            DataLoader.loadData("data/courses.txt", "data/requirements.txt");
            Course[] courses = DataLoader.getCourses();
            Requirement[] requirements = DataLoader.getRequirements();
            Scanner scanner = new Scanner(System.in);
            System.out.print("Enter year:");
            int year = scanner.nextInt();
            System.out.println("Which term are you starting in? (F/S)")
            char firstSem = scanner.nextChar();
            System.out.println("Which track?");
            System.out.println("1: Computational Science and Engineering");
            System.out.println("2: Visual Computing");
            System.out.println("3: Database and Information Systems");
            System.out.println("4: Algorithmic Foundations");
            System.out.println("5: Machine Intelligence");
            System.out.println("6: Programming Languages");
            System.out.println("7: Security");
            System.out.println("8: Software Engineering");
            System.out.println("9: Systems Software");
            int track = scanner.nextInt();
            Scheduler.schedule(courses, requirements, track, year, firstSem, 15);
            OutputHandler outputHandler = new OutputHandler();

        } catch (Exception e) {
          e.printStackTrace();
        }
    }
}
