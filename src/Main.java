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
                System.out.print("Which term are you starting in? (F/S): ");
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
            char option;
            System.out.print("Add completed courses? (Y/N): ");
            option = scanner.next().charAt(0);
            int coursesCompleted = 0;
            if (option == 'Y') {
                //iterates through the courses list
                for (int i = 0; i < courses.length; i++) {
                    boolean hasPrerequisites = true;
                    //If the prerequisite is already answered no, then don't ask for this course
                    for (int j = 0; j < courses[i].getPrerequisites().length; j++) {
                        for (int k = 0; k < courses.length; k++) {
                            if (courses[i].getPrerequisites()[j].equals(courses[k].getId())) {
                                if (!courses[k].getCompleted() && !courses[k].getAsked()) {
                                    hasPrerequisites = false;
                                    break;
                                }
                            }
                        }
                    }
                    if (!hasPrerequisites) {
                        continue;
                    }
                    courses[i].setAsked(true);
                    System.out.print("Have you completed " + courses[i].getName() + "? (Y/N/Q): ");
                    option = scanner.next().charAt(0);
                    if (option == 'Y') {
                        coursesCompleted++;
                        courses[i].complete();
                    }
                    else if (option == 'Q') {
                        break;
                    }
                }
            }
            Scheduler.schedule(courses, year, firstSem, maxCredits, coursesCompleted);
            List<Term> terms = Scheduler.getTerms(); //fetches the calculated terms from Scheduler
            System.out.println("\n-------------------------------------\n");
            System.out.println("Sample Schedule: ");
            for (int i = 0; i < terms.size(); i++) {
              System.out.println(terms.get(i));
            }
        } catch (Exception e) {
          e.printStackTrace();
        }
    }
}
