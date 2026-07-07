package application;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class GreeterApplication extends Application {

    @Override
    public void start(Stage window) {

        Label insctructionText = new Label("Enter your name to start.");
        TextField enterName = new TextField();
        Button button = new Button("Start");
        GridPane layout = new GridPane();
        layout.add(insctructionText, 0, 0);
        layout.add(enterName, 0, 1);
        layout.add(button, 0, 2);

        layout.setPrefSize(300, 180);
        layout.setAlignment(Pos.CENTER);
        layout.setVgap(10);
        layout.setHgap(10);
        layout.setPadding(new Insets(20, 20, 20, 20));

        Scene loginScene = new Scene(layout);
      
        Label welcomeText = new Label("Welcome ");

        StackPane welcomeLayout = new StackPane();
        welcomeLayout.setPrefSize(300, 180);
        welcomeLayout.setAlignment(Pos.CENTER);
        welcomeLayout.getChildren().add(welcomeText);

        Scene welcomeScene = new Scene(welcomeLayout);

        button.setOnAction((event) ->{
            welcomeText.setText(welcomeText.getText() + enterName.getText() + "!");
            window.setScene(welcomeScene);
        });

        window.setTitle("GreetingApp");
        window.setScene(loginScene);
        window.show();
    }

    public static void main(String[] args) {
        launch(GreeterApplication.class);
    }
}
