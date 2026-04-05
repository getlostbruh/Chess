package presentatie;

import java.util.Arrays;
import logica.*;
import logica.pieces.*;


public class main {
    static void main(String[] args) {
        Board board = new Board();

        board.movePiece(new Position(1, 0), new Position(2, 0));

        IO.println(board);


    }
}
