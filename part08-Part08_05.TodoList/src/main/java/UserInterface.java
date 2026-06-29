
import java.util.Scanner;

public class UserInterface {
    private TodoList taskList;
    private Scanner scanner;

    public UserInterface(TodoList taskList, Scanner scanner) {
        this.scanner = scanner;
        this.taskList = taskList;
    }

    public void start() {

        while (true) {
            System.out.print("Command: ");
            String enterCommand = scanner.nextLine();

            switch (enterCommand) {
                case "stop":
                    return;
                case "add":
                    System.out.print("To add: ");
                    String enterTask = scanner.nextLine();
                    this.taskList.add(enterTask);
                    break;
                case "list":
                    this.taskList.print();
                    break;
                case "remove":
                    System.out.print("Which one is removed? ");
                    int enterNumber = Integer.valueOf(scanner.nextLine());
                    this.taskList.remove(enterNumber);
                    break;
                default:
                    System.out.println("Wrong input!\nTry again!");
                    break;
            }
        }
    }
}
