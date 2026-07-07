package buttonandlabel;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import javafx.scene.layout.FlowPane;;

public class ButtonAndLabelApplication extends Application {

    @Override
    public void start(Stage window){
        Button buttonComponent = new Button("Button");
        Label labelComponent = new Label("Text");

        FlowPane componentGroup = new FlowPane();
        componentGroup.getChildren().add(buttonComponent);
        componentGroup.getChildren().add(labelComponent);

        Scene view = new Scene(componentGroup);
        window.setTitle("Button and Label Application");
        window.setScene(view);
        window.show();
    }
    public static void main(String[] args) {
        launch(ButtonAndLabelApplication.class);
    }

}
