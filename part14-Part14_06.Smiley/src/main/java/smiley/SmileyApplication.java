package smiley;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.ColorPicker;
import javafx.scene.layout.BorderPane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class SmileyApplication extends Application {

    @Override
    public void start(Stage window){
        Canvas canvas = new Canvas(500,500);
        GraphicsContext painter = canvas.getGraphicsContext2D();
        BorderPane layout = new BorderPane();
        
        painter.setFill(Color.BLACK);
        painter.fillRect(150, 100, 50, 50);
        painter.fillRect(300, 100, 50, 50);

        painter.fillRect(300, 350, 50, 50);
        painter.fillRect(250, 350, 50, 50);
        painter.fillRect(200, 350, 50, 50);
        painter.fillRect(150, 350, 50, 50);
        painter.fillRect(100, 300, 50, 50);
        painter.fillRect(350, 300, 50, 50);
        layout.setCenter(canvas);


        Scene scene = new Scene(layout);
        window.setScene(scene);
        window.show();
    }

    public static void main(String[] args) {
        launch(SmileyApplication.class);
    }

}
