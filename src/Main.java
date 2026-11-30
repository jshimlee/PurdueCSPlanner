import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to PurdueCSPlanner!");
        try {
            DataLoader.loadData("data/courses.txt");
            Course[] courses = DataLoader.getCourses();
            Scanner scanner = new Scanner(System.in);
            System.out.print("Enter year:");
            int year = scanner.nextInt();
            System.out.println("Which term are you starting in? (F/S)");
            char firstSem = scanner.next().charAt(0);
            Scheduler.schedule(courses, year, firstSem, 15);
            List<Term> terms = Scheduler.getTerms();
            for (int i = 0; i < terms.size(); i++) {
              System.out.print(terms.get(i));
            }
        } catch (Exception e) {
          e.printStackTrace();
        }
    }
}
