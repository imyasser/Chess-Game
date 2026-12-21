package com.chess.view;

import com.chess.model.Board;
import com.chess.model.pieces.Piece;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.io.File;
import java.io.IOError;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class BoardPanel extends JPanel {
    public static final int pixelSize = 80;//1120 / 8
    public static final int BOARD_SIZE = 8*pixelSize;
    private Board board;
    private Map<String, Image> piecesImages;
    private Image backgroundImage;

    private int row_slected = -1;
    private int col_slected = -1;

    private Image backgroudImage;
    public BoardPanel(Board board,String file){
        this.setPreferredSize(new Dimension(BOARD_SIZE,BOARD_SIZE));

        try {
            this.backgroudImage = ImageIO.read(new File(file));
        }catch (IOException e){
            System.err.println("Error" + e.getMessage());
        }
        this.board = board;
        this.piecesImages = new HashMap<>();

        load_pieces_img();

        addMouseListener(new MouseAdapter() {

            @Override
            public void mousePressed(MouseEvent e) {
                int col = e.getX() / pixelSize;
                int row = e.getY() / pixelSize;

                if(row < 0 || row > 7 || col < 0 || col >7){
                    return;
                }

                if(row_slected == -1){
                    if(board.grid[row][col] !=null){
                        row_slected = row;
                        col_slected = col;
                        repaint();
                    }
                }else{
                    board.movePiece(row_slected,col_slected,row,col);

                    row_slected = -1;
                    col_slected = -1;
                    repaint();
                }
            }

        });
    }

    private void load_pieces_img(){
        String [] names = {
                "wp", "wr", "wn", "wb", "wq", "wk",
                "bp", "br", "bn", "bb", "bq", "bk"
        };

        for(String n : names){
            try{
                Image img = ImageIO.read(new File("assets/pieces/" + n + ".png"));
                piecesImages.put(n,img);
            }catch(IOException e){
                System.out.println("err");
            }
        }
    }
    @Override
    protected void paintComponent(Graphics g){
        super.paintComponent(g);
        if(backgroudImage!=null){
            g.drawImage(backgroudImage,0,0,BOARD_SIZE,BOARD_SIZE,this);
        }

        if(row_slected !=-1 && col_slected !=-1){
            g.setColor(new Color(255,255,0,120));
            g.fillRect(col_slected*pixelSize,row_slected*pixelSize,pixelSize,pixelSize);
        }

        for(int row=0;row<8;row++)
            for(int col =0; col < 8; col++){
                Piece piece = board.grid[row][col];
                if(piece!=null){
                    Image img = piecesImages.get(piece.Update_name());
                    if(img !=null) {
                        g.drawImage(img, col * pixelSize, row * pixelSize, pixelSize, pixelSize, this);
                    }
                }
            }
    }


}
