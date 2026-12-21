package com.chess.model;

import com.chess.model.pieces.*;
public class GameState {
    protected String curTurn = "White";

    public boolean check(Piece p){
        if(p!=null && p.color.equals(curTurn)){
            return true;
        }else{
            return false;
        }
    }

}
