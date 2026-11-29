public class Term {
    Semester curSemester;
    int year;
    Course[] courses;
    public Term (Course[] courses, int year, Semester curSemester) {
        this.curSemester = curSemester;
        this.courses = courses;
        this.year = year;
    }
}
