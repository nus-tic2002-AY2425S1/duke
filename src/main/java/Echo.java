import java.util.Scanner;

public class Echo {
    public static void main(String[] args) {
        System.out.println("________________________________");
        System.out.println("Hello! I'm Echo");
        System.out.println("What can I do for you?");

        Scanner sc = new Scanner(System.in);
        String userInput;
        String[] tasks = new String[100];
        int taskCounter = 0;

        while (true) {
            userInput = sc.nextLine();

            if (userInput.equalsIgnoreCase("bye")) {
                System.out.println("________________________________");
                System.out.println("Bye. Hope to see you again soon!");
                System.out.println("________________________________");
                break;
            }
            else if (userInput.equalsIgnoreCase("list")) {
                System.out.println("________________________________");
                for (int i = 0; i < taskCounter; i++) {
                    System.out.println(i+1 + ". " + tasks[i]);
                }
                System.out.println("________________________________");
            }
            else  {
                tasks[taskCounter] = userInput;
                System.out.println("________________________________");
                System.out.println("added: " + userInput);
                System.out.println("________________________________");
                taskCounter++;
            }
        }




    }
}
