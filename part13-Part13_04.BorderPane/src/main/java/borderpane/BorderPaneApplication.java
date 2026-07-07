package borderpane;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.application.Application;

public class BorderPaneApplication extends Application{

    @Override
    public void start(Stage window){
        BorderPane layout = new BorderPane();
        layout.setTop(new Label("NORTH"));
        layout.setBottom(new Label("SOUTH"));
        layout.setRight(new Label("EAST"));
        layout.setLeft(new Label("WEST"));

        Scene view = new Scene(layout);
        window.setTitle("BorderPane Test");
        window.setScene(view);
        window.show();
    }

    public static void main(String[] args) {
        launch(BorderPaneApplication.class);
    }

}
