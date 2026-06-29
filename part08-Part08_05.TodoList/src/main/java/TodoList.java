import java.util.ArrayList;

public class TodoList {
    private ArrayList<String> toDoList;

    public TodoList() {
        this.toDoList = new ArrayList<>();
    }

    public void add(String task) {
        this.toDoList.add(task);
    }

    public void print() {
        int index = 1;
        for (String task : toDoList) {
            System.out.println(index + ": " + task);
            index++;
        }
    }

    public void remove(int number) {
        this.toDoList.remove(number-1);
    }
}
