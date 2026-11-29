public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to PurdueCSPlanner!");
        DataLoader loader = new DataLoader("data/courses.txt", "data/courses.txt");
        UserPrompter prompter = new UserPrompter();
        Scheduler scheduler = new Scheduler();
        OutputHandler outputHandler = new OutputHandler();
    }
}
