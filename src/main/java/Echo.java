import java.util.Scanner;

public class Echo {
    public static void main(String[] args) {
        System.out.println("________________________________");
        System.out.println("Hello! I'm Echo");
        System.out.println("What can I do for you?");

        Scanner sc = new Scanner(System.in);
        String userInput;

        while (true) {
            userInput = sc.nextLine();

            if (userInput.equalsIgnoreCase("bye")) {
                System.out.println("________________________________");
                System.out.println("Bye. Hope to see you again soon!");
                System.out.println("________________________________");
                break;
            }
            else  {
                System.out.println(userInput);
            }
        }




    }
}
