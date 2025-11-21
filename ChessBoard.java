package chess.game;

import chess.pieces.*;
import chess.patterns.factory.PieceFactory;

import java.io.Serial;
import java.io.Serializable;


public class ChessBoard implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;
    private final Piece[][] board;
    private static final int BOARD_SIZE = 8;
    
    public ChessBoard() {
        board = new Piece[BOARD_SIZE][BOARD_SIZE];
        initializeBoard();
    }
    
    /**
     * Usa la factory per creare i pezzi
     */
    private void initializeBoard() {
        
        // Pezzi bianchi
        board[7][0] = PieceFactory.createPiece("ROOK", true);
        board[7][1] = PieceFactory.createPiece("KNIGHT", true);
        board[7][2] = PieceFactory.createPiece("BISHOP", true);
        board[7][3] = PieceFactory.createPiece("QUEEN", true);
        board[7][4] = PieceFactory.createPiece("KING", true);
        board[7][5] = PieceFactory.createPiece("BISHOP", true);
        board[7][6] = PieceFactory.createPiece("KNIGHT", true);
        board[7][7] = PieceFactory.createPiece("ROOK", true);
        
        for (int col = 0; col < BOARD_SIZE; col++) {
            board[6][col] = PieceFactory.createPiece("PAWN", true);
        }
        
        // Pezzi neri
        board[0][0] = PieceFactory.createPiece("ROOK", false);
        board[0][1] = PieceFactory.createPiece("KNIGHT", false);
        board[0][2] = PieceFactory.createPiece("BISHOP", false);
        board[0][3] = PieceFactory.createPiece("QUEEN", false);
        board[0][4] = PieceFactory.createPiece("KING", false);
        board[0][5] = PieceFactory.createPiece("BISHOP", false);
        board[0][6] = PieceFactory.createPiece("KNIGHT", false);
        board[0][7] = PieceFactory.createPiece("ROOK", false);
        
        for (int col = 0; col < BOARD_SIZE; col++) {
            board[1][col] = PieceFactory.createPiece("PAWN", false);
        }
    }

    public boolean isKingInCheck(boolean isWhite) {
        Position kingPos = getKingPosition(isWhite);
        if (kingPos == null) return false;

        return isPositionUnderAttack(kingPos, !isWhite);
    }

    public Piece getPiece(int row, int col) {
        if (isValidPosition(row, col)) {
            return board[row][col];
        }
        return null;
    }
    
    public Piece getPiece(Position pos) {
        return getPiece(pos.row(), pos.col());
    }
    
    public void setPiece(int row, int col, Piece piece) {
        if (isValidPosition(row, col)) {
            board[row][col] = piece;
        }
    }
    
    public void setPiece(Position pos, Piece piece) {
        setPiece(pos.row(), pos.col(), piece);
    }
    
    public boolean isValidPosition(int row, int col) {
        return row >= 0 && row < BOARD_SIZE && col >= 0 && col < BOARD_SIZE;
    }
    
    public boolean isValidPosition(Position pos) {
        return isValidPosition(pos.row(), pos.col());
    }
    
    /**
     * Fai la mossa scelta
     */
    public void makeMove(Move move) {
        Position from = move.getFrom();
        Position to = move.getTo();
        
        Piece piece = getPiece(from);
        setPiece(to, piece);
        setPiece(from, null);
        
        if (piece != null) {
            piece.setMoved(true);
        }
    }
    
    /**
     * Trova il re di uno specifico giocatore
     */
    public Position getKingPosition(boolean isWhite) {
        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int col = 0; col < BOARD_SIZE; col++) {
                Piece piece = board[row][col];
                if (piece instanceof King && piece.isWhite() == isWhite) {
                    return new Position(row, col);
                }
            }
        }
        return null;
    }

    public boolean isPositionUnderAttack(Position pos, boolean byWhite) {
        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int col = 0; col < BOARD_SIZE; col++) {
                Piece piece = board[row][col];
                if (piece != null && piece.isWhite() == byWhite) {
                    if (piece.canMove(new Position(row, col), pos, this)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
    
    public static int getBoardSize() {
        return BOARD_SIZE;
    }
    
    /**
     * Crea una copia della scacchiera in uso
     */
    public ChessBoard copy() {
        ChessBoard copy = new ChessBoard();
        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int col = 0; col < BOARD_SIZE; col++) {
                if (board[row][col] != null) {
                    copy.board[row][col] = board[row][col].copy();
                }
            }
        }
        return copy;
    }
}
