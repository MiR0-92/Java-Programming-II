package application;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
// END SOLUTION
public class VocabularyPracticeApplication extends Application {
    private Dictionary dictionary;
   
    public void init() throws Exception{
        this.dictionary = new Dictionary();
    }

    @Override
    public void start(Stage window) throws Exception{
        PractiseView practiseView = new PractiseView(dictionary);
        InputView inputView = new InputView(dictionary);

        BorderPane layout = new BorderPane();

        HBox menu = new HBox();

        
        menu.setPadding(new Insets(20,20,20,20));
        menu.setSpacing(10);

        Button enterButton = new Button("Enter new words");
        Button practiseButton = new Button("Practise");

        menu.getChildren().addAll(enterButton,practiseButton);
        layout.setTop(menu);
        
        enterButton.setOnAction((event) -> layout.setCenter(inputView.getView()));
        practiseButton.setOnAction((event) -> layout.setCenter(practiseView.getView()));
        layout.setCenter(inputView.getView());
        Scene scene = new Scene(layout, 400, 300);

        window.setTitle("DictionaryApp");
        window.setScene(scene);
        window.show();
    }

    public static void main(String[] args) {
        launch(VocabularyPracticeApplication.class,args);
    }

    
}
