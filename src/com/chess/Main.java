package com.chess;

import com.chess.model.Board;
import com.chess.view.GameWindow;

public class Main {
    public static void main(String[] args){
        Board board = new Board();
        GameWindow gameWindow = new GameWindow(board);
        gameWindow.setVisible(true);
    }
}
