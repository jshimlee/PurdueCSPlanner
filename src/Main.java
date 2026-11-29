public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to PurdueCSPlanner!");
        DataLoader loader = new DataLoader("file1.txt", "file2.txt");
        UserPrompter prompter = new UserPrompter();
        Scheduler scheduler = new Scheduler();
        OutputHandler outputHandler = new OutputHandler();
    }
}
