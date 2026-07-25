
// Abstract base class demonstrating Abstraction & Encapsulation
abstract class Piece {
    private String color; // "White" or "Black"

    public Piece(String color) {
        this.color = color;
    }

    public String getColor() {
        return color;
    }

    // Abstract method demonstrating Polymorphism
    public abstract boolean isValidMove(int startX, int startY, int endX, int endY);
}

// Inherited subclass: Rook
class Rook extends Piece {
    public Rook(String color) {
        super(color);
    }

    @Override
    public boolean isValidMove(int startX, int startY, int endX, int endY) {
        // Rook moves straight horizontally or vertically
        return startX == endX || startY == endY;
    }
}

// Inherited subclass: Knight
class Knight extends Piece {
    public Knight(String color) {
        super(color);
    }

    @Override
    public boolean isValidMove(int startX, int startY, int endX, int endY) {
        // Knight moves in an 'L' shape (2x1 or 1x2)
        int dx = Math.abs(startX - endX);
        int dy = Math.abs(startY - endY);
        return (dx == 1 && dy == 2) || (dx == 2 && dy == 1);
    }
}

public class ChessGame {
    public static void main(String[] args) {
        Piece whiteRook = new Rook("White");
        Piece blackKnight = new Knight("Black");

        System.out.println("Rook move (0,0 to 0,5): " + whiteRook.isValidMove(0, 0, 0, 5));
        System.out.println("Knight move (0,0 to 1,2): " + blackKnight.isValidMove(0, 0, 1, 2));
    }
}