package homework;
import java.util.ArrayDeque;
import java.util.Scanner;
public class practice21 {
    public static void addTask (String task,boolean highPriority){
        if (highPriority) {
            taskQueue.addFirst(task);
            System.out.println("Added high-priority task to front: " + task);
        } else {
            taskQueue.addLast(task);
            System.out.println("Added normal task to back: " + task);
        }
    }

    static ArrayDeque<String> taskQueue = new ArrayDeque<>();



    public static void processTask () {
        if (taskQueue.isEmpty()) {
            System.out.println("No tasks to process!");
        } else {
            String task = taskQueue.pollFirst();
            System.out.println("Processing task: " + task);
        }
    }

    public static void showTasks () {
        if (taskQueue.isEmpty()) {
            System.out.println("Task queue is empty.");
        } else {
            System.out.println("Current tasks: " + taskQueue);
        }
    }

    public static void main (String[]args){
        Scanner scanner = new Scanner(System.in);



            while (true) {
                System.out.println("--- Task Scheduler ---");
                System.out.println("1. Add normal task");
                System.out.println("2. Add high-priority task");
                System.out.println("3. Process task");
                System.out.println("4. Show all tasks");
                System.out.println("5. Exit");
                System.out.print("Your choice: ");

                int choice = scanner.nextInt();
                scanner.nextLine();

                if (choice == 1) {
                    System.out.print("Enter task name: ");
                    String task = scanner.nextLine();
                    addTask(task, false);
                } else if (choice == 2) {
                    System.out.print("Enter task name: ");
                    String task = scanner.nextLine();
                    addTask(task, true);
                } else if (choice == 3) {
                    processTask();
                } else if (choice == 4) {
                    showTasks();
                } else if (choice == 5) {
                    System.out.println("Exiting...");
                    break;
                } else {
                    System.out.println("Invalid choice!");
                }
            }


        }
    }

