package ticTacToe;

public class Game {
    private int turn;
    private String[][] board;

    public Game() {
        this.turn = 0;
        this.board = new String[3][3];

    }

    public boolean isSquareMarked(int x, int y) {
        return getSymbolAt(x, y) == null;
    }

    public String getSymbolAt(int x, int y) {
        return this.board[x][y];
    }

    public String setNextSymbol(int x, int y) {
        String next = "X";
        if (next.equals(getSymbolAt(x, y))) {
            next = "O";
        }
        return next;
    }

    public void setSymbolAt(int x, int y) {

        if (turn % 2 == 0) {
            this.board[x][y] = "X";

            this.turn = 1;
        } else {
            this.board[x][y] = "O";

            this.turn = 0;
        }

    }

    public int checkWinCondition() {
        String[] possibleCombinations = { checkAllColumns(), checkAllRows(), checkAllDiagonals() };

        for (int i = 0; i < possibleCombinations.length; i++) {
            if (possibleCombinations[i].equals("XXX")) {
                return 1;

            } else if (possibleCombinations[i].equals("OOO")) {
                return 2;
            }
        }

        return 0;

    }

    private String checkAllColumns() {

        String win = "";
        for (int x = 0; x < board.length; x++) {
            for (int y = 0; y < board[x].length; y++) {
                win += board[x][y];
            }

            if (win.equals("XXX")) {
                return win;
            } else if (win.equals("OOO")) {
                return win;
            } else {
                win = "";
            }
        }
        return win;
    }

    private String checkAllRows() {

        String win = "";
        for (int x = 0; x < board.length; x++) {
            for (int y = 0; y < board[x].length; y++) {
                win += board[y][x];
            }

            if (win.equals("XXX")) {
                return win;
            } else if (win.equals("OOO")) {
                return win;
            } else {
                win = "";
            }
        }
        return win;
    }

    private String checkAllDiagonals() {
        String win = "";
        String d1 = "";
        String d2 = "";
        for (int x = 0; x < board.length; x++) {
            int y = this.board.length - 1;
            d1 += this.board[x][x];
            d2 += this.board[x][y - x];
        }
        if (d1.equals("XXX") || d2.equals("XXX")) {
            win = "XXX";
            return win;
        }
        if (d1.equals("OOO") || d2.equals("OOO")) {
            win = "OOO";
            return win;
        }
        return win;
    }
    public void reset(){
        this.turn = 0;
        
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board.length; j++) {
                this.board[i][j] = null;
            }
        }
    }
}
