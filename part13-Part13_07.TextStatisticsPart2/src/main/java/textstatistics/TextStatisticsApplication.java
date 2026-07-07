package textstatistics;

import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;

import java.util.Arrays;

import javafx.application.Application;

public class TextStatisticsApplication extends Application {

    @Override
    public void start(Stage window) {
        BorderPane layout = new BorderPane();

        HBox textComponents = new HBox();
        textComponents.setSpacing(10);
        Label letter = new Label("Letters:");
        Label word = new Label("Words:");
        Label longest = new Label("The longest word is:");

        textComponents.getChildren().add(letter);
        textComponents.getChildren().add(word);
        textComponents.getChildren().add(longest);
        TextArea text = new TextArea();
        layout.setCenter(text);
        layout.setBottom(textComponents);

        text.textProperty().addListener((change, oldValue, newValue) -> {
            int letters = newValue.length();
            String[] parts = newValue.split(" ");
            int words = parts.length;
            String longestWord = Arrays.stream(parts)
                    .sorted((s1, s2) -> s2.length() - s1.length()).findFirst().get();
            letter.setText("Letters: " + letters);
            word.setText("Words: " + words);
            longest.setText("The longest word is: " + longestWord);

        });

        Scene view = new Scene(layout);
        window.setTitle("TextStatisticsApp");
        window.setScene(view);
        window.show();
    }

    public static void main(String[] args) {
        launch(TextStatisticsApplication.class);
    }

}
