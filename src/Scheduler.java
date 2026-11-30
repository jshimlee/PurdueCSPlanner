/*
 * This class takes in a list of courses given by DataLoader and organizes them into terms.
 * The algorithm respects course prerequisites and the credits per term limit.
 *
 */

import java.util.List;
import java.util.ArrayList;

public class Scheduler {
    private static Course[] courses; //Complete list of courses fetched from DataLoader
    private static List<Term> terms;
    private static int maxHeight;
    private static int coursesFinished;
    private static int maxCredits; //Maxmimum credits per term
    public static void schedule(Course[] courses, int curYear, char seasonChar, int maxCredits, int completed) throws IllegalArgumentException {
        Scheduler.courses = courses;
        Scheduler.maxHeight = 1;
        Scheduler.coursesFinished = completed;
        Scheduler.maxCredits = maxCredits;
        Season curSeason;
        Scheduler.terms = new ArrayList<Term>();
        if (seasonChar == 'F') { //convert the user input into a season
            curSeason = Season.FALL;
        }
        else if (seasonChar == 'S') {
            curSeason = Season.SPRING;
        }
        else {
            throw new IllegalArgumentException();
        }
        for (int i = 0; i < courses.length; i++) { //calculates the height of each course using a recursive method
            updateHeight(courses[i]);
        }
        while (coursesFinished < courses.length) {
            terms.add(newTerm(curYear, curSeason)); //adds a new term to the terms list
            if (curSeason == Season.SPRING) { //swaps the current season and conditionally increments the year
                curSeason = Season.FALL;
            }
            else {
              curSeason = Season.SPRING;
              curYear++;
            }
        }
    }
    public static void updateHeight(Course curCourse) { //updates the height of each course so the algorithm prioritizes longer chains
        //iterates through the course's prerequisites
        for (int i = 0; i < curCourse.getPrerequisites().length; i++) {
            //searches the course array for the prerequisite
            for (int j = 0; j < courses.length; j++) {
                if (curCourse.getPrerequisites()[i].equals(courses[j].getId())) {
                    //height of a prerequisite needs to be at least 1 higher than the course
                    courses[j].setHeight(Math.max(courses[j].getHeight(), curCourse.getHeight() + 1));
                    maxHeight = Math.max(maxHeight, courses[j].getHeight());
                    updateHeight(courses[j]);
                }
            }
        }
    }
    public static Term newTerm(int year, Season season) throws IllegalArgumentException {
        List<Course> termCourses = new ArrayList<Course>();
        boolean foundCourse = false;
        int totalCredits = 0;
        for (int height = Scheduler.maxHeight; height > 0; height--) {//starts with the highest height course first
            for (int i = 0; i < courses.length; i++) { //interates through course array
                //checks if the height matches the goal height, the course is incomplete, and the term has the credits to fit this course
                if (height == courses[i].getHeight() && !courses[i].getCompleted() && (courses[i].getCredits() + totalCredits <= maxCredits)) {
                    boolean hasPrerequisites = true;
                    //Checks to see if the course's prerequisites are complete
                    for (int j = 0; j < courses[i].getPrerequisites().length; j++) {
                        for (int k = 0; k < courses.length; k++) {
                            if (courses[i].getPrerequisites()[j].equals(courses[k].getId())) {
                                if (!courses[k].getCompleted()) {
                                    hasPrerequisites = false;
                                    break;
                                }
                            }
                        }
                    }
                    if (hasPrerequisites) {
                        foundCourse = true;
                        termCourses.add(courses[i]); //add the course to the term
                        totalCredits += courses[i].getCredits();
                        coursesFinished++;
                    }
                }
            }
        }
        //complete the courses in the current term
        for (int i = 0; i < termCourses.size(); i++) {
            termCourses.get(i).complete();
        }
        if (!foundCourse) { //Throws an exception if the term is still empty
          throw new IllegalArgumentException();
        }
        return new Term(termCourses, totalCredits, year, season);
    }
    public static List<Term> getTerms() {
        return terms;
    }
}
