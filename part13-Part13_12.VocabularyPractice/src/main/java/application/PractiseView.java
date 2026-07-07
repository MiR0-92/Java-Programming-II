package application;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;

public class PractiseView {
    
    private Dictionary dictionary;
    private String word;

    public PractiseView(Dictionary dictionary) {
        this.dictionary = dictionary;
        this.word = this.dictionary.getRandomWord();
    }

    public Parent getView() {
        GridPane layout = new GridPane();

        Label text = new Label("Translate the word '" + this.word + "'");
        TextField enterText = new TextField();

        layout.setAlignment(Pos.CENTER);
        layout.setVgap(10);
        layout.setHgap(10);
        layout.setPadding(new Insets(10, 10, 10, 10));

        Button button = new Button("Check");

        Label result = new Label();

        layout.add(text, 0, 0);
        layout.add(enterText, 0, 1);
        layout.add(button, 0, 2);
        layout.add(result, 0, 3);

        button.setOnAction((event) -> {

            String enteredWord = enterText.getText();

            if (enteredWord.equals(this.dictionary.get(word))) {
                result.setText("Correct!");
            } else {
                result.setText("Incorrect. The translation of the word '" + word + "' is '" + dictionary.get(word) + "'.");
                return;
            }

            this.word = this.dictionary.getRandomWord();
            text.setText("Translate the word '" + this.word + "'");
            enterText.clear();
        });

        return layout;
    }
}
