/*
 * Terms are created by the Scheduler class to be printed to the console.
 *
 */

import java.util.List;
import java.util.ArrayList;

public class Term {
    private Season season;
    private int year;
    private List<Course> courses;
    private int credits;
    public Term (List<Course> courses, int credits, int year, Season season) {
        this.courses = courses;
        this.season = season;
        this.year = year;
        this.credits = credits;
    }
    public String toString() {
        String output = "";
        if (season == Season.FALL) {
            output += "Fall ";
        }
        else {
            output += "Spring ";
        }
        output += year;
        output += (" (" + credits + " credits):\n");
        for (int i = 0; i < courses.size(); i++) {
            output += courses.get(i).toString(); //gets course details using its toString() method
            output += "\n";
        }
        return output;
    }
    public void addCredits(int amount) {
        credits += amount;
    }
}
