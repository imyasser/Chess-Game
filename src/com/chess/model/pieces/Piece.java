package com.chess.model.pieces;

import com.chess.model.Board;

public class Piece {
    public String name;
    public String color;
    public int row,col;


    public Piece(String name, String color, int row, int col){
        this.name = name;
        this.color = color;
        this.row = row;
        this.col = col;
    }

    public boolean canMove(Board board, int newRow, int newCol){
        if(newRow < 0 || newRow > 7 || newCol<0 || newCol > 7){
            return false;
        }
        return true;
    }

    public String Update_name(){
        String s ;
        if(color.equals("White")){
            s = "w";
        }else{
            s = "b";
        }
        if(name.equals("Knight")){
            return s + "n";
        }
        return s + name.substring(0,1).toLowerCase();

    }
}
