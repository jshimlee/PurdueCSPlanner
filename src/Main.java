public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to PurdueCSPlanner!");
        try {
          DataLoader.loadData("data/courses.txt", "data/requirements.txt");
          Course[] courses = DataLoader.getCourses();

          UserPrompter prompter = new UserPrompter();
          Scheduler scheduler = new Scheduler();
          OutputHandler outputHandler = new OutputHandler();

        } catch (Exception e) {
          e.printStackTrace();
        }
    }
}
