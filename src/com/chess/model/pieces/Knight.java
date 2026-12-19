package com.chess.model.pieces;

public class Knight extends Piece {
    public Knight(String name, String color, int row, int col){
        super(name, color, row, col);
    }

    @Override
    public boolean canMove(int newRow,int newCol){
        if(!super.canMove(newRow,newCol)){
            return false;
        }
        return true;
    }
}
