package com.chess.model.pieces;

import com.chess.model.Board;

public class Pawn extends Piece {
    public Pawn(String name, String color, int row, int col) {
        super(name, color, row, col);
    }

    @Override
    public boolean canMove(Board board, int newRow, int newCol) {
        if (!super.canMove(board, newRow, newCol)) {
            return false;
        }

        int dir;
        if(color.equals("White")){
            dir = -1;
        }else{
            dir = 1;
        }
        int startRow = color.equals("White") ? 6 : 1;
        int row_diff = newRow - row;
        int col_diff = Math.abs(newCol - col);

        if(col_diff==0 && row_diff == dir && board.grid[newRow][newCol]==null){
            return true;
        }


        return false;
    }
}
