package logica;

import logica.pieces.Color;

import java.util.Objects;

public abstract class Piece {
    private String symbol;
    private Color color;

    public Piece(String symbol, Color color) {
        this.symbol = symbol;
        this.color = color;
    }

    public String getSymbol() {
        String RESET = "\u001B[0m";
        String colorCode = (color == Color.WHITE) ? "\u001B[97m" : "\u001B[31m";
        return colorCode + symbol + RESET;
    }



//    public abstract boolean isValidMove(Position target, Board board);


    @Override
    public String toString() {
        return symbol;
    }
}
