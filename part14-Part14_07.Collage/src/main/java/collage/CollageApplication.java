package collage;

import javafx.application.Application;
import static javafx.application.Application.launch;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.image.PixelReader;
import javafx.scene.image.PixelWriter;
import javafx.scene.image.WritableImage;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class CollageApplication extends Application {

    @Override
    public void start(Stage stage) {

        // the example opens the image, creates a new image, and copies the opened image
        // into the new one, pixel by pixel
        Image sourceImage = new Image("file:monalisa.png");

        PixelReader imageReader = sourceImage.getPixelReader();

        int width = (int) sourceImage.getWidth();
        int height = (int) sourceImage.getHeight();

        WritableImage targetImage = new WritableImage(width, height);
        PixelWriter imageWriter = targetImage.getPixelWriter();

        for (int y = 0; y < height / 2; y++) {

            for (int x = 0; x < width / 2; x++) {

                Color color = imageReader.getColor(x * 2, y * 2);
                double red = color.getRed() ;
                double green = color.getGreen();
                double blue = color.getBlue();
                double opacity = color.getOpacity();

                Color newColor = new Color(red = 1.0 - red, green = 1.0 - green, blue = 1.0 - blue, opacity);

                imageWriter.setColor(x, y, newColor);
                imageWriter.setColor(x, y + height/2, newColor);

                imageWriter.setColor(x + width / 2, y, newColor);
                imageWriter.setColor(x + width / 2, y + height/2, newColor);

            }

        }

        ImageView image = new ImageView(targetImage);
        Pane pane = new Pane();

        pane.getChildren().addAll(image);
        stage.setScene(new Scene(pane, sourceImage.getWidth(), sourceImage.getHeight()));
        stage.show();
    }

    public static void main(String[] args) {
        launch(CollageApplication.class);
    }

}
