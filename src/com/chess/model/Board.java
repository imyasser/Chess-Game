package com.chess.model;

import com.chess.model.pieces.*;

public class Board {
    public Piece[][] grid = new Piece[8][8];

    private GameState gameState = new GameState();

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

    public boolean movePiece(int init_row,int init_col,int next_row, int next_col) {
        Piece p = grid[init_row][init_col];

        if(!gameState.check(p)){
            return false;
        }

        //we goonna check if there is piece to move and the next step is a new square

        if (p == null || (grid[init_row][init_col] == grid[next_row][next_col])) {
            return false;
        }
        //prevent to take the same piece color
        if (grid[next_row][next_col] != null && grid[next_row][next_col].color.equals(p.color) ) {
            return false;
        }

        if(!p.canMove(this, next_row, next_col)){
            return false;
        }

        grid[next_row][next_col] = p;
        p.row = next_row;
        p.col = next_col;
        grid[init_row][init_col] = null;

        if(gameState.curTurn.equals("White")){
            gameState.curTurn = "Black";
        }else{
            gameState.curTurn = "White";
        }
        return true;
    }

}
