package notifier;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.application.Application;

public class NotifierApplication extends Application {

    @Override
    public void start(Stage window){
        VBox groupComponents = new VBox();
        Button button = new Button("Update");
        TextField text = new TextField();
        Label label = new Label();
        groupComponents.getChildren().addAll(text, button, label);

        button.setOnAction((event) -> {
            label.setText(text.getText());
    });
        Scene view = new Scene(groupComponents);

        window.setTitle("NotifierApp");
        window.setScene(view);
        window.show();
    }

    public static void main(String[] args) {
        launch(NotifierApplication.class);
    }

}
