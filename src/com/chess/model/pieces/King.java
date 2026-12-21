package com.chess.model.pieces;

import com.chess.model.Board;

public class King extends Piece {
    public King(String name, String color, int row, int col){
        super(name, color, row, col);
    }

    @Override
    public boolean canMove(Board board, int newRow, int newCol) {
        if (!super.canMove(board, newRow, newCol)) {
            return false;
        } else if ((Math.abs(newRow - row) == 1 || Math.abs(newCol - col) == 1)){
            return true;
        }
        return false;
    }
}
