package mooc.logic;

import mooc.ui.UserInterface;

public class ApplicationLogic {
    private UserInterface ui;

    public ApplicationLogic(UserInterface ui){
        this.ui = ui;
    }

    public void execute(int times){
        for (int index = times; index > 0; index--){
            System.out.println("Application logic is working");
            this.ui.update();
        }
    }
}
