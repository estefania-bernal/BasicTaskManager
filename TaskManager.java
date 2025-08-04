import java.util.Scanner;
import java.util.ArrayList;

public class TaskManager {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int totalPriority = 0;
        ArrayList<String> tasks = new ArrayList<>();

        System.out.println("Please type your name: ");
        String name = sc.nextLine();

        System.out.println("Welcome to your task manager, " + name);
        System.out.println("1. Add a task");
        System.out.println("2. Look at the tasks");
        System.out.println("3. Go out");
        System.out.println();

        System.out.println(name + ", select an option, please: ");
        int option = sc.nextInt();
        sc.nextLine();

        if (option >= 1 && option <= 3) {
            if (option == 1) {
                System.out.println("Name of the task: ");
                String taskName = sc.nextLine();

                int priority;
                do {
                    System.out.println("Priority (from 1 to 5): ");
                    while (!sc.hasNextInt()) {
                        System.out.println("That is not a number " + name + ", please enter a number between 1 and 5");
                        sc.next();
                    }
                    priority = sc.nextInt();
                    if (priority < 1 || priority > 5){
                        System.out.println("Invalid priority " + name + ", please enter a number between 1 and 5");
                    }
                } while (priority < 1 || priority > 5);

                totalPriority += priority;

                System.out.println("Task added: " + taskName + " (priority: " + priority + ")");
                System.out.println("Total priority: " + totalPriority);



            } else if (option == 2) {
                if (tasks.isEmpty()){
                    System.out.println("There are not tasks yet, " + name);
                } else {
                    System.out.println("Your tasks: ");
                    for (String task : tasks ){
                        System.out.println("- " + task);
                    }
                }
            } else {
                System.out.println(name + ", have a nice day, bye!");
            }
        } else {
            System.out.println(name + ", that is an invalid option!");
        }
        sc.close();
    }
}
