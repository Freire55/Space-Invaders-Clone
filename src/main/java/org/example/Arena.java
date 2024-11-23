package org.example;

import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;

import java.util.ArrayList;
import java.util.List;

public class Arena {


    private int cols;
    private int rows;

    private int score;

    private List<Block> blocks;

    public Arena(int cols, int rows, int score){
        this.cols = cols;
        this.rows= rows;
        this.score = score;

        blocks = new ArrayList<>();
        blocks.add(new Block(15, 45, 5, 3));
        blocks.add(new Block(45, 45, 5, 3));
        blocks.add(new Block(80, 45, 5, 3));
        blocks.add(new Block(110, 45, 5, 3));

    }

    public int getCols() {
        return this.cols;
    }


    public int getRows() {
        return this.rows;
    }

    public int getScore() {
        return this.score;
    }

    public void draw(TextGraphics graphics){
        graphics.setBackgroundColor(TextColor.Factory.fromString("#111111" ));
        graphics.fillRectangle(new TerminalPosition(0, 0), new
                TerminalSize(cols, rows), ' ');
        graphics.setForegroundColor(TextColor.Factory.fromString("#ffffff"));
        graphics.putString(new TerminalPosition(10, 10), "SCORE: " + score);
        for (Block block : blocks) {
            block.draw(graphics);
        }
    }



}

