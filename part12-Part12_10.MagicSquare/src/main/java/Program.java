import java.util.ArrayList;

public class Program {

    public static void main(String[] args) {
        // Test the MagicSquare class here
        MagicSquareFactory squareFactory = new MagicSquareFactory();
        MagicSquare square = squareFactory.createMagicSquare(3);
        square.print();
        System.out.println(square.sumsAreSame());

    }

}
