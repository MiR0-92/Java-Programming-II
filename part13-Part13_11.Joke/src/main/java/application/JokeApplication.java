package application;
import java.util.Stack;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import javafx.stage.Window;

public class JokeApplication extends Application{

    @Override

    public void start(Stage window){

        BorderPane layout = new BorderPane();
        HBox menu = new HBox();

        menu.setPadding(new Insets(20,20,20,20));
        menu.setSpacing(10);

        Button jokeButton = new Button("Joke");
        Button answerButton = new Button("Answer");
        Button explainButton = new Button("Explanation");

        menu.getChildren().addAll(jokeButton,answerButton,explainButton);

        layout.setTop(menu);

        StackPane jokeLayout = createView("What do you call a bear with no teeth?");
        StackPane answerLayout = createView("A gummy bear.");
        StackPane explainLayout = createView("Gummy bears are made of gum. Not real bears, therefore they have no teeth.");

        jokeButton.setOnAction((event) -> layout.setCenter(jokeLayout));
        answerButton.setOnAction((event) -> layout.setCenter(answerLayout));
        explainButton.setOnAction((event) -> layout.setCenter(explainLayout));

        layout.setCenter(jokeLayout);

        Scene scene = new Scene(layout);
        window.setTitle("JokeApp");
        window.setScene(scene);
        window.show();
        
    }

    private StackPane createView(String text){

        StackPane layout = new StackPane();
        layout.setPrefSize(300, 180);
        layout.getChildren().add(new Label(text));
        layout.setAlignment(Pos.CENTER);

        return layout;
    }

    public static void main(String[] args) {
        launch(JokeApplication.class);
    }
}
