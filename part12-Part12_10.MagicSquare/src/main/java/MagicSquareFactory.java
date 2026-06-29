
public class MagicSquareFactory {

    public MagicSquare createMagicSquare(int size) {

        MagicSquare square = new MagicSquare(size);

        // implement the creation of a magic square with the Siamese method algorithm
        // here

        int currX = square.getWidth()/2;
        int currY = 0;

        square.placeValue(currX, currY, 1);

        int prevX = 0;
        int prevY = 0;

        for (int i = 1; i < square.getWidth() * square.getWidth(); i++) {

            currY -= 1;
            prevY = currY+1;

            if (currY < 0) {
                currY = square.getHeight() - 1;

            } else if (prevY > square.getHeight() -1){
                prevY = square.getHeight()-1;
            }

            currX += 1;
            prevX = currX-1;

            if (currX > square.getWidth() - 1){
                currX = 0;

            } else if (prevX < 0){
                prevX = 0;
            }

            if (square.readValue(currX, currY) != 0) {
                prevY +=1;
                square.placeValue(prevX, prevY, i + 1);
                currX = prevX;
                currY = prevY;
                continue;
            }

            square.placeValue(currX, currY, i + 1);

        }

        return square;
    }

}
