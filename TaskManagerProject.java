
import java.util.Scanner;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author 3mara
 */
public class TaskManagerProject {
    
    
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
          final int MAX_USERS = 10; // Maximum number of users 
        final int MAX_TASKS = 50; // Maximum number of tasks 

        String[] usernames = new String[MAX_USERS];
        String[] passwords = new String[MAX_USERS];

        String[] taskDescriptions = new String[MAX_TASKS];
        String[] taskDueDates = new String[MAX_TASKS]; // Store due dates as strings 
        int[] taskPriorities = new int[MAX_TASKS];
        String[] taskAssignedUsers = new String[MAX_TASKS];
        boolean[] taskCompletionStatus = new boolean[MAX_TASKS];

        int userCount = 0; // Current number of users 
        int taskCount = 0; // Current number of tasks 

        String currentUsername = null; // To track the logged-in user 

        Scanner input = new Scanner(System.in);
        int choice;

        do {
            // Display menu (adjust based on login status) 
            System.out.println("\nProcedural Task Manager:");
            if (currentUsername == null) {
                System.out.println("1. Register");
                System.out.println("2. Login");
            } else {
                System.out.println("1. Add Task");
                System.out.println("2. Mark Task as Complete");
                System.out.println("3. View Tasks");
                System.out.println("4. Search Tasks");
                System.out.println("5. Logout");
            }
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = input.nextInt();
            input.nextLine(); // Consume newline 

            switch (choice) {
                case 1:
                    if (currentUsername == null) {
                        // Register 
                        if (userCount < MAX_USERS) {
                            System.out.print("Enter username: ");
                            String username = input.nextLine();
                            // *TODO: Check if username already exists (call findUserIndex)* 
                            int userIndex = findUserIndex(userCount, usernames, username);
                            if (userIndex != -1) {
                                System.out.println("Username already exists");
                                break;
                            }
                            System.out.print("Enter password: ");
                            String password = input.nextLine();
                            // *TODO: Register the user (call registerUser)* 
                            registerUser(userCount, usernames, username, passwords, password);
                            userCount++;
                            // --- String Manipulation for Username --- 
                            // *TODO: Convert username to uppercase and display* 
                            System.out.println("Username in uppercase: " + username.toUpperCase());
                            // *TODO: Extract and display the first character of the username* 
                            System.out.println("First character in username: " + username.charAt(0));
                            System.out.println("");

                        } else {
                            System.out.println("User limit reached. Cannot register more users.");
                        }
                    } else {
                        // Add task 
                        if (taskCount < MAX_TASKS) {
                            System.out.print("Enter task description: ");
                            String description = input.nextLine();
                            System.out.print("Enter due date (YYYY-MM-DD): ");
                            String dueDate = input.nextLine(); // Store due date as string 
                            while ((dueDate.length() != 10) || (dueDate.charAt(4) != '-') || (dueDate.charAt(7) != '-')) {
                                System.out.print("Enter due date (YYYY-MM-DD): ");
                                dueDate = input.nextLine();
                            }

                            System.out.print("Enter priority (1-high, 2-medium, 3-low): ");
                            int priority = input.nextInt();
                            input.nextLine(); // Consume newline 
                            // *TODO: Validate priority level* 
                            while (priority != 1 && priority != 2 && priority != 3) {
                                System.out.print("Enter priority (1-high, 2-medium, 3-low): ");
                                priority = input.nextInt();
                                input.nextLine(); // Consume newline 
                            }
                            System.out.print("Enter assigned user (username): ");
                            String assignedUser = input.nextLine();
                            // *TODO: Check if assigned user exists (call findUserIndex)* 
                            int userIndex = findUserIndex(userCount, usernames, assignedUser);
                            if (userIndex == -1) {
                                System.out.println("Username dose not exist");
                                break;
                            }
                            // *TODO: Add the task (call addTask)* 
                            addTask(taskCount, taskDescriptions, description, taskDueDates, dueDate,
                                    taskPriorities, priority, taskAssignedUsers, assignedUser, taskCompletionStatus);
                            taskCount++;
                        } else {
                            System.out.println("Task limit reached. Cannot add more tasks.");
                        }
                    }
                    break;
                case 2:
                    if (currentUsername == null) {
                        // Login 
                        System.out.print("Enter username: ");
                        String username = input.nextLine();
                        System.out.print("Enter password: ");
                        String password = input.nextLine();
                        // *TODO: Log in the user (call loginUser)* 
                        boolean loginFlag = loginUser(userCount, username, usernames, password, passwords);
                        if (!loginFlag) {
                            System.out.println("Username dose not exist");
                            break;
                        }
                        currentUsername = username;
                    } else {
                        // Mark task as complete 
                        System.out.print("Enter task index to mark as complete: ");
                        int taskIndex = input.nextInt();
                        input.nextLine(); // Consume newline 
                        // *TODO: Mark the task as complete (call markTaskComplete)* 
                        while (taskIndex >= taskCount || taskIndex < 0) {
                            System.out.println("Error: please enter a valid task Index");
                            taskIndex = input.nextInt();
                            input.nextLine(); // Consume newline 
                        }

                        markTaskComplete(taskIndex, taskCompletionStatus);
                    }
                    break;
                case 3:
                    if (currentUsername != null) {
                        // View tasks 
                        System.out.print("Filter by (priority/due date/assigned user/status): ");
                        String filterType = input.nextLine();
                        System.out.print("Enter filter value: ");
                        String filterValue = input.nextLine();
                        if (filterType.equalsIgnoreCase("priority")) {
                            while (!filterValue.equals("1") && !filterValue.equals("2") && !filterValue.equals("3")) {
                                System.out.print("Enter priority (1-high, 2-medium, 3-low): ");
                                filterValue = input.nextLine();
                                input.nextLine(); // Consume newline 
                            }
                        }
                        if (filterType.equalsIgnoreCase("due date")) {
                            while ((filterValue.length() != 10) || (filterValue.charAt(4) != '-') || (filterValue.charAt(7) != '-')) {
                                System.out.print("Enter due date (YYYY-MM-DD): ");
                                filterValue = input.nextLine();
                                input.nextLine(); // Consume newline 
                            }
                        }
                        if (filterType.equalsIgnoreCase("assigned user")) {
                            int userIndex;
                            do {
                                userIndex = findUserIndex(userCount, usernames, filterValue);
                                System.out.println("Username dose not exist, try again");
                                filterValue = input.nextLine();
                                input.nextLine(); // Consume newline 
                            } while (userIndex == -1);
                        }

                        // *TODO: View tasks with filtering (call viewTasks)* 
                        viewTasks(taskCount, filterType, filterValue, taskPriorities, taskDueDates, taskAssignedUsers, taskCompletionStatus, taskDescriptions);

                    } else {
                        System.out.println("You must be logged in to view tasks.");
                    }
                    break;
                case 4:
                    if (currentUsername != null) {
                        // Search tasks 
                        System.out.print("Enter search keywords: ");
                        String keywords = input.nextLine();
                        // *TODO: Search for tasks (call searchTasks)* 

                        searchTasks(taskCount, taskDescriptions, taskDueDates, taskPriorities, taskCompletionStatus, taskAssignedUsers, keywords);
                    } else {
                        System.out.println("You must be logged in to search tasks.");
                    }
                    break;
                case 5:
                    if (currentUsername != null) {
                        // Logout 
                        // *TODO: Log out the user (call logoutUser)* 
                        currentUsername = logoutUser(currentUsername);
                    } else {
                        System.out.println("You are not logged in.");
                    }
                    break;
                case 0:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 0);

        input.close();
    }
// --- Helper Functions (to be implemented) --- 

    public static int findUserIndex(int userCount, String[] usernames, String username) {
        for (int i = 0; i < userCount; i++) {
            if (usernames[i].equalsIgnoreCase(username)) {
                return i;
            }
        }

        return -1;
    }
//-----------------------------

    public static void registerUser(int userCount, String[] usernames, String username, String[] passwords, String password) {
        usernames[userCount] = username;
        passwords[userCount] = password;
        System.out.println("User registerd successfully.");
    }
//-----------------------------

    public static void addTask(int taskCount, String[] taskDescriptions, String taskDescription, String[] taskDueDates, String taskDueDate,
            int[] taskPriorities, int taskPriority, String[] taskAssignedUsers, String taskAssignedUser,
            boolean[] taskCompletionStatus) {
        taskDescriptions[taskCount] = taskDescription;
        taskDueDates[taskCount] = taskDueDate;
        taskPriorities[taskCount] = taskPriority;
        taskAssignedUsers[taskCount] = taskAssignedUser;
        taskCompletionStatus[taskCount] = false;
        System.out.println("Task added successfully.");

        System.out.println("First character of description is uppercase: " + Character.isUpperCase(taskDescriptions[taskCount].charAt(0)));
        int uppercaseCont = 0;
        for (int i = 0; i < taskDescriptions[taskCount].length(); i++) {
            if (Character.isUpperCase(taskDescriptions[taskCount].charAt(i))) {
                uppercaseCont++;
            }
        }
        System.out.println("Number of uppercase letters in description is: " + uppercaseCont);
        if (taskPriority == 1) {
            System.out.println("Priority level: High");
        } else if (taskPriority == 2) {
            System.out.println("Priority level: Medium");
        } else {
            System.out.println("Priority level: Low");
        }
        boolean DigitFlag = false;
        for (int i = 0; i < taskAssignedUsers[taskCount].length(); i++) {
            if (Character.isDigit(taskAssignedUsers[taskCount].charAt(i))) {
                DigitFlag = true;
                break;
            }
        }
        System.out.println("Assigned user's username contain a digit: " + DigitFlag);
    }

//-----------------------------
    public static boolean loginUser(int userCount, String username, String[] usernames, String password, String[] passwords) {

        for (int i = 0; i < userCount; i++) {
            if (username.equalsIgnoreCase(usernames[i]) && password.equals(passwords[i])) {
                return true;
            }
        }

        return false;
    }

//-----------------------------
    public static void markTaskComplete(int taskIndex, boolean[] taskCompletionStatus) {

        taskCompletionStatus[taskIndex] = true;
    }

//-----------------------------
    public static void viewTasks(int taskCount, String filterType, String filterValue, int[] taskPriorities,
            String[] taskDueDates, String[] taskAssignedUsers, boolean[] taskCompletionStatus, String[] taskDescriptions) {
        //(//status)
        if (filterType.equalsIgnoreCase("priority")) {
            int priority = Integer.parseInt(filterValue);
            /*int priority;
            if (filterValue.equalsIgnoreCase("High")) {
                priority = 1;
            } else if (filterValue.equalsIgnoreCase("Medium")) {
                priority = 2;
            } else {
                priority = 3;
            }*/
            System.out.println("Tasks:");
            for (int i = 0; i < taskCount; i++) {
                if (taskPriorities[i] == priority) {
                    System.out.println(" - " + taskDescriptions[i] + "(Due: " + taskDueDates[i] + ", Priority: " + taskPriorities[i] + ", Assigned to: "
                            + taskAssignedUsers[i] + ", Complete: " + taskCompletionStatus[i] + ")");
                }
            }
        } else if (filterType.equalsIgnoreCase("due date")) {
            System.out.println("Tasks:");
            for (int i = 0; i < taskCount; i++) {
                if (taskDueDates[i].equals(filterValue)) {
                    System.out.println(" - " + taskDescriptions[i] + "(Due: " + taskDueDates[i] + ", Priority: " + taskPriorities[i] + ", Assigned to: "
                            + taskAssignedUsers[i] + ", Complete: " + taskCompletionStatus[i] + ")");
                }
            }
        } else if (filterType.equalsIgnoreCase("assigned user")) {
            System.out.println("Tasks:");
            for (int i = 0; i < taskCount; i++) {
                if (taskAssignedUsers[i].equalsIgnoreCase(filterValue)) {
                    System.out.println(" - " + taskDescriptions[i] + "(Due: " + taskDueDates[i] + ", Priority: " + taskPriorities[i] + ", Assigned to: "
                            + taskAssignedUsers[i] + ", Complete: " + taskCompletionStatus[i] + ")");
                }
            }
        } else if (filterType.equalsIgnoreCase("status")) {
            System.out.println("Tasks:");
            for (int i = 0; i < taskCount; i++) {
                String completionStatus = taskCompletionStatus[i] + "";
                if (completionStatus.equalsIgnoreCase(filterValue)) {
                    System.out.println(" - " + taskDescriptions[i] + "(Due: " + taskDueDates[i] + ", Priority: " + taskPriorities[i] + ", Assigned to: "
                            + taskAssignedUsers[i] + ", Complete: " + taskCompletionStatus[i] + ")");
                }
            }
            /*
            boolean completionStatus;

            if (filterValue.equalsIgnoreCase("true")) {
                completionStatus = true;
            } else {
                completionStatus = false;
            }
             */
        }
    }

//-----------------------------
    public static void searchTasks(int taskCount, String[] taskDescriptions, String[] taskDueDates, int[] taskPriorities,
            boolean[] taskCompletionStatus, String[] taskAssignedUsers, String keywords) {
        
        for (int i = 0; i < taskCount; i++) 
        {
            String description = taskDescriptions[i];
            int startIndex = 0;

            for (int j = 0; j <= description.length(); j++) //Aisha Ali
            {
                if (j == description.length() || description.charAt(j) == ' ') 
                {
                    String word = description.substring(startIndex, j);

                    if (word.equalsIgnoreCase(keywords)) 
                    {
                        System.out.println(" - " + taskDescriptions[i] + "(Due: " + taskDueDates[i] + ", Priority: " + taskPriorities[i] + ", Assigned to: "
                                + taskAssignedUsers[i] + ", Complete: " + taskCompletionStatus[i] + ")");
                    }
                    // Update startIndex to the next character after the space
                    startIndex = j + 1;
                }
            }
        }
    }

//-----------------------------
    public static String logoutUser(String currentUsername) {
        System.out.println("User " + currentUsername + " has been logged out.");
        return null;
    }
    
}


