package lecture10;

// to represent a tetris piece
interface ITetrisPiece {
    int SCREEN_HEIGHT = 30;
}

// to share implementation common to all tetris pieces
abstract class ATetrisPiece implements ITetrisPiece {
    int xPos;
    int yPos;

    ATetrisPiece(int xPos, int yPos) {
        this.xPos = xPos;
        this.yPos = yPos;
    }

    ATetrisPiece(int xPos) {
        this(xPos, SCREEN_HEIGHT);
    }
}

// to represent a 2x2 tetris piece
class Square extends ATetrisPiece {

    Square(int topLeftX, int topLeftY) {
        super(topLeftX, topLeftY);
    }

    Square(int topLeftX) {
        super(topLeftX);
    }
}

// to represent an L-shaped tetris piece
class LShape extends ATetrisPiece {

    LShape(int cornerX, int cornerY) {
        super(cornerX, cornerY);
    }

    LShape(int cornerX) {
        super(cornerX);
    }
}

class ExamplesTetris {
    ExamplesTetris() {};

    // calls the first constructor and creates a square at position (3, 15)
    ITetrisPiece square1 = new Square(3, 15);

    // calls the second constructor and create a square at position (3, 30)
    ITetrisPiece square2 = new Square(3);
}