package com.chess.model.pieces;

import com.chess.model.Board;

public class Knight extends Piece {
    public Knight(String name, String color, int row, int col){
        super(name, color, row, col);
    }

    @Override
    public boolean canMove(Board board, int newRow, int newCol) {
        int row_diff = Math.abs(newRow - row);
        int col_diff = Math.abs(newCol - col);
        if(!super.canMove(board, newRow, newCol)) {
            return false;
        }else if (((row_diff == 2 && col_diff == 1) || (row_diff == 1 && col_diff == 2))){
            return true;
        }
        return false;
    }
}
