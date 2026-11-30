import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

/*
 * This is the entry point to the program. First, it loads the data from courses.txt using the DataLoader class.
 * Then it prompts the user for their starting term and credit cap. It passes that data into Scheduler, which
 * organizes them into a list of terms. Then Main prints out each of the terms in the term list.
 *
 */

public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to PurdueCSPlanner!");
        try {
            DataLoader.loadData("data/courses.txt");
            Course[] courses = DataLoader.getCourses();
            Scanner scanner = new Scanner(System.in);
            System.out.print("Enter Starting year: ");
            int year = scanner.nextInt();
            char firstSem;
            while (true) {
                System.out.println("Which term are you starting in? (F/S)");
                firstSem = scanner.next().charAt(0);
                if (firstSem == 'F' || firstSem == 'S') {
                    break;
                }
                System.out.println("Invalid char.");
            }
            int maxCredits = 0;
            while (true) { //repeatedly asks the user for a credit cap until they give a large enough number
                System.out.println("What is the maximum number of credits you want to take each term?");
                maxCredits = scanner.nextInt();
                if (maxCredits < 5) { //below 5 credits per term is invalid
                  System.out.println("More credits per term required!");
                }
                else {
                  break;
                }
            }
            Scheduler.schedule(courses, year, firstSem, maxCredits);
            List<Term> terms = Scheduler.getTerms(); //fetches the calculated terms from Scheduler
            System.out.println("Sample Schedule: ");
            for (int i = 0; i < terms.size(); i++) {
              System.out.println(terms.get(i));
            }
        } catch (Exception e) {
          e.printStackTrace();
        }
    }
}
