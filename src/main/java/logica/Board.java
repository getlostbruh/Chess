package logica;

import logica.pieces.*;

import java.util.Arrays;
import java.util.Objects;

public class Board {
    private final Piece[][] grid;

    public Board() {
        grid = new Piece[8][8];
        initializeBoard();
    }

    public void setPiece(Piece piece, int x, int y) {
        grid[x][y] = piece;
    }

    public Piece getpiece(int x, int y) {
        return grid[x][y];
    }

    public void initializeBoard(){
        // black part
        setPiece(new Rook(Color.BLACK), 0, 0);
        setPiece(new Rook(Color.BLACK), 0, 7);
        setPiece(new Knight(Color.BLACK), 0, 1);
        setPiece(new Knight(Color.BLACK), 0, 6);
        setPiece(new Bishop(Color.BLACK), 0, 2);
        setPiece(new Bishop(Color.BLACK), 0, 5);
        setPiece(new Queen(Color.BLACK), 0, 4);
        setPiece(new King(Color.BLACK), 0, 3);
        setPiece(new Pawn(Color.BLACK), 1, 0);
        setPiece(new Pawn(Color.BLACK), 1, 1);
        setPiece(new Pawn(Color.BLACK), 1, 2);
        setPiece(new Pawn(Color.BLACK), 1, 3);
        setPiece(new Pawn(Color.BLACK), 1, 4);
        setPiece(new Pawn(Color.BLACK), 1, 5);
        setPiece(new Pawn(Color.BLACK), 1, 6);
        setPiece(new Pawn(Color.BLACK), 1, 7);


        // white part
        setPiece(new Rook(Color.WHITE), 7, 0);
        setPiece(new Rook(Color.WHITE), 7, 7);
        setPiece(new Knight(Color.WHITE), 7, 1);
        setPiece(new Knight(Color.WHITE), 7, 6);
        setPiece(new Bishop(Color.WHITE), 7, 2);
        setPiece(new Bishop(Color.WHITE), 7, 5);
        setPiece(new Queen(Color.WHITE), 7, 4);
        setPiece(new King(Color.WHITE), 7, 3);
        setPiece(new Pawn(Color.WHITE), 6, 0);
        setPiece(new Pawn(Color.WHITE), 6, 1);
        setPiece(new Pawn(Color.WHITE), 6, 2);
        setPiece(new Pawn(Color.WHITE), 6, 3);
        setPiece(new Pawn(Color.WHITE), 6, 4);
        setPiece(new Pawn(Color.WHITE), 6, 5);
        setPiece(new Pawn(Color.WHITE), 6, 6);
        setPiece(new Pawn(Color.WHITE), 6, 7);
    }

    public void movePiece(Position fromXY, Position toXY){
        grid[toXY.getX()][toXY.getY()] = grid[fromXY.getX()][fromXY.getY()];
        grid[fromXY.getX()][fromXY.getY()] = null;
    }

    public boolean isOccupied(Position position) {
        return grid[position.getX()][position.getY()] != null;
    }


    public String centerText(String symbol, int length){

        int padding = length - visibleLength(symbol);
        int leftPadding = padding / 2;
        int rightPadding = padding - leftPadding;

        return " ".repeat(leftPadding) + symbol + " ".repeat(rightPadding);
    }

    public int visibleLength(String symbol) {
        return symbol.replaceAll("\u001B\\[[;\\d]*m", "").length();
    }


    @Override
    public String toString() {
        StringBuilder result = new StringBuilder();
        int counter = 7;

        // Actual logic for printing board + numbers on side
        for (int row = 0; row < 8; row++){
            result.append(counter).append("  ");
            for (int column = 0; column < 8; column++){
                String symbol = grid[row][column] == null ? "." : grid[row][column].getSymbol();
                result.append(centerText(symbol, 8));
            }
            result.append("\n");
            counter--;
        }

        // Adds A B C D E F G H under the board
        result.append("   ");
        for (int column = 0; column < 8; column++) {
            String letter = String.valueOf((char) ('A' + column));
            result.append(centerText(letter, 8));
        }

        return result.toString();
    }
}
