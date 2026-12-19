package com.chess.model;

import com.chess.model.pieces.*;

public class Board {
    public Piece[][] grid = new Piece[8][8];

    public Board(){
        setupPieces();
    }

    public void setupPieces(){
        grid[0][0] = new Rook("Rook", "Black", 0, 0);
        grid[0][1] = new Knight("Knight", "Black", 0, 1);
        grid[0][2] = new Bishop("Bishop", "Black", 0, 2);
        grid[0][3] = new Queen("Queen", "Black", 0, 3);
        grid[0][4] = new King("King", "Black", 0, 4);
        grid[0][5] = new Bishop("Bishop", "Black", 0, 5);
        grid[0][6] = new Knight("Knight", "Black", 0, 6);
        grid[0][7] = new Rook("Rook", "Black", 0, 7);
        for (int col = 0; col < 8; col++) {
            grid[1][col] = new Pawn("Pawn", "Black", 1, col);
        }


        for (int col = 0; col < 8; col++) {
            grid[6][col] = new Pawn("Pawn", "White", 6, col);
        }


        grid[7][0] = new Rook("Rook", "White", 7, 0);
        grid[7][1] = new Knight("Knight", "White", 7, 1);
        grid[7][2] = new Bishop("Bishop", "White", 7, 2);
        grid[7][3] = new Queen("Queen", "White", 7, 3);
        grid[7][4] = new King("King", "White", 7, 4);
        grid[7][5] = new Bishop("Bishop", "White", 7, 5);
        grid[7][6] = new Knight("Knight", "White", 7, 6);
        grid[7][7] = new Rook("Rook", "White", 7, 7);
    }

}
