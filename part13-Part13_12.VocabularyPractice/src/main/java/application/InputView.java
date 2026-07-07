package application;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;

public class InputView {
    private Dictionary dictionary;

    public InputView(Dictionary dictionary) {
        this.dictionary = dictionary;
    }

    public Parent getView() {
        GridPane layout = new GridPane();

        Label text = new Label("Word");
        TextField enterText = new TextField();
        Label translation = new Label("Translation");
        TextField enterTranslation = new TextField();

        layout.setAlignment(Pos.CENTER);
        layout.setVgap(10);
        layout.setHgap(10);
        layout.setPadding(new Insets(10,10,10,10));

         Button button = new Button("Add the word pair");

        layout.add(text, 0, 0);
        layout.add(enterText, 0, 1);
        layout.add(translation, 0, 2);
        layout.add(enterTranslation, 0, 3);
        layout.add(button, 0, 4);


        button.setOnAction((event) -> {
        String enteredWord = enterText.getText();
        String translatedWord = enterTranslation.getText();

        this.dictionary.add(enteredWord, translatedWord);
        enterText.clear();
        enterTranslation.clear();

        });

        return layout;
    }
}
