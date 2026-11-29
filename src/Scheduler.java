public class Scheduler {
    private static Course[] courses;
    private static Term[] terms;
    public static void schedule(Course[] courses, int year, char firstSem, int maxCredits) {
        Scheduler.courses = courses;
        for (int i = 0; i < courses.length; i++) {
            updateHeight(courses[i]);
        }
    }
    public static void updateHeight(Course curCourse) {
        for (int i = 0; i < curCourse.getPrerequisites().length; i++) {
            for (int j = 0; j < courses.length; j++) {
                if (curCourse.getPrerequisites()[i].equals(courses[j].getId())) {
                    courses[j].setHeight(Math.max(courses[j].getHeight(), curCourse.getHeight() + 1));
                    System.out.println("" + courses[j].getId() + " has height of " + courses[j].getHeight());
                    updateHeight(courses[j]);
                }
            }
        }
    }
}
