package org.example;

import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;

public class Block {


    private int x;
    private int y;
    private int width;
    private int height;
    private char[][] shape;


    public Block(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;


        shape = new char[height][width];
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                shape[i][j] = 'X';
            }
        }
    }


    public void draw(TextGraphics graphics) {
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                if (shape[i][j] == 'X') {
                    if (i == height - 1) {
                        if (j == 1 || j == 2 || j == 3) {
                            continue;
                        }
                    } else if (i == height - 2) {
                        if (j == 2) {
                            continue;
                        }
                    }
                    graphics.setForegroundColor(TextColor.Factory.fromString("#ffffff"));
                    graphics.putString(new TerminalPosition(x + j * 3, y + i * 2), "X");
                }
            }
        }
    }


    public int getX() {
        return this.x;
    }

    public int getY() {
        return this.y;
    }

    public int getHeight() {
        return this.height;
    }

    public int getWidth() {
        return this.width;
    }

    public char[][] getShape() {
        return this.shape;
    }
}
