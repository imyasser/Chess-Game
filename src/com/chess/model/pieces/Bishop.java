package com.chess.model.pieces;

import com.chess.model.Board;

public class Bishop extends Piece {
    public Bishop(String name, String color, int row, int col){
        super(name, color, row, col);
    }

    @Override
    public boolean canMove(Board board, int newRow, int newCol){
        if(!super.canMove(board, newRow, newCol)){
            return false;
        }
        return true;
    }
}
