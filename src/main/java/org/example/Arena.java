package org.example;

import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;

public class Arena {


    private int cols;
    private int rows;

    public Arena(int cols, int rows){
        this.cols = cols;
        this.rows= rows;

    }

    public int getCols() {
        return cols;
    }


    public int getRows() {
        return rows;
    }

    public void draw(TextGraphics graphics){
        graphics.setBackgroundColor(TextColor.Factory.fromString("#336699" ));
        graphics.fillRectangle(new TerminalPosition(0, 0), new
                TerminalSize(cols, rows), ' ');
    }

    public void setSize(int cols, int rows){
        this.cols = cols;
        this.rows = rows;
    }


}

