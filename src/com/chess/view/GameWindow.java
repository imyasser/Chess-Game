package com.chess.view;

import com.chess.model.Board;

import javax.swing.*;

public class GameWindow extends JFrame {
    public GameWindow(Board board){

        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setTitle("Chess");
        this.setResizable(false);
        BoardPanel boardPanel = new BoardPanel(board,"assets/board.png");
        add(boardPanel);
        pack();
        setLocationRelativeTo(null);

    }
}
