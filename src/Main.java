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
            int maxCredits = 0;
            while (true) {
                System.out.println("What is the maximum number of credits you want to take each term?");
                maxCredits = scanner.nextInt();
                if (maxCredits < 5) {
                  System.out.println("More credits per term required!");
                }
                else {
                  break;
                }
            }
            Scheduler.schedule(courses, year, firstSem, maxCredits);
            List<Term> terms = Scheduler.getTerms();
            System.out.println("Sample Schedule: ");
            for (int i = 0; i < terms.size(); i++) {
              System.out.println(terms.get(i));
            }
        } catch (Exception e) {
          e.printStackTrace();
        }
    }
}
