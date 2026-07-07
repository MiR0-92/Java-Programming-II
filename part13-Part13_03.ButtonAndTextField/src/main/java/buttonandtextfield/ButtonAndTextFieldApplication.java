package buttonandtextfield;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.scene.layout.FlowPane;;

public class ButtonAndTextFieldApplication extends Application {

    @Override
    public void start(Stage window){
        Button buttonComponent = new Button("Click me");
        TextField textFieldComponent = new TextField("Write some text");

        FlowPane groupComponent = new FlowPane();
        groupComponent.getChildren().add(textFieldComponent);
        groupComponent.getChildren().add(buttonComponent);

        Scene view = new Scene(groupComponent);
        window.setTitle("Button and TextField Application");
        window.setScene(view);
        window.show();
    }
    public static void main(String[] args) {
        launch(ButtonAndTextFieldApplication.class);
    }

}
