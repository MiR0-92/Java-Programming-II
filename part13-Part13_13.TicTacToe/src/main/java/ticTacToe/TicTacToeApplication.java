package ticTacToe;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class TicTacToeApplication extends Application {
    int moves = 0;
    Game game = new Game();
    Button[][] buttons = new Button[3][3];

    @Override
    public void start(Stage window) {

        VBox layout = new VBox();
        layout.setAlignment(Pos.CENTER);
        
        Label text = new Label("Turn: X");
        text.setFont(new Font("Arial Black", 40));

        GridPane board = new GridPane();
        board.setHgap(10);
        board.setVgap(10);
        board.setAlignment(Pos.CENTER);
        board.setPadding(new Insets(20, 75, 20, 75));

        Button play = new Button("Play again");
        play.setVisible(false);
        play.setFont(new Font("Arial Black", 12));
        layout.setMargin(play, new Insets(15));
        play.setOnAction((event) -> {
        
            text.setText("Turn: X");

            for (int x = 0; x < buttons.length; x++) {
                for (int y = 0; y < buttons.length; y++) {
                    buttons[x][y].setText("");
                }
            }
            board.setDisable(false);
            play.setVisible(false);
            game.reset();
            moves = 0;
        });

        for (int x = 0; x < 3; x++) {

            for (int y = 0; y < 3; y++) {

                Button cButton = new Button("");
                cButton.setFont(new Font("Arial Black", 40));
                cButton.setAlignment(Pos.CENTER);
                cButton.setPrefSize(100, 100);
                buttons[x][y] = cButton;
                board.add(cButton, x, y);

            }
        }
        for (int x = 0; x < buttons.length; x++) {

            for (int y = 0; y < buttons[x].length; y++) {
                final int btnX = x;
                final int btnY = y;

                Button cButton = buttons[x][y];

                cButton.setOnAction((event) -> {

                    if (game.isSquareMarked(btnX, btnY)) {
                        game.setSymbolAt(btnX, btnY);
                        cButton.setText(game.getSymbolAt(btnX, btnY));
                        text.setText("Turn: " + game.setNextSymbol(btnX, btnY));
                        moves++;

                        if (game.checkWinCondition() == 1 && moves <= 9) {
                            text.setText("X Wins!");
                            
                            board.setDisable(true);
                            play.setVisible(true);

                        } else if (game.checkWinCondition() == 2 && moves <= 9) {
                            text.setText("O Wins!");
                            
                            board.setDisable(true);
                            play.setVisible(true);
                        } else if (game.checkWinCondition() != 1 && game.checkWinCondition() != 2 && moves == 9) {
                            text.setText("Draw!");
                            board.setDisable(true);
                            play.setVisible(true);
                        }
                    }

                });

            }
        }

        layout.getChildren().addAll(text, board, play);
        Scene view = new Scene(layout, 450, 450);

        window.setTitle("TicTacToe");
        window.setScene(view);
        window.show();

    }

    public static void main(String[] args) {
        launch(TicTacToeApplication.class, args);
    }

}
