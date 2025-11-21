package chess.game;


import java.io.Serial;
import java.io.Serializable;


public record Position(int row, int col) implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    @Override
    public String toString() {
        return "(" + row + ", " + col + ")";
    }

    public String toAlgebraic() {
        char file = (char) ('a' + col);
        int rank = 8 - row;
        return "" + file + rank;
    }
}
