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
                shape[i][j] = '█';
            }
        }
    }

    public boolean hit(int bulletX, int bulletY) {
        int relativeX = (bulletX - x) / 3;
        int relativeY = (bulletY - y) / 2;


        if (relativeX >= 0 && relativeX < width && relativeY >= 0 && relativeY < height && shape[relativeY][relativeX] == '█') {
            shape[relativeY][relativeX] = ' ';
            return true;
        }
        return false;
    }

    public boolean isEmpty() {
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                if (shape[i][j] == '█') return false;
            }
        }
        return true;
    }


    public void draw(TextGraphics graphics) {
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                if (shape[i][j] == '█') {
                    graphics.setForegroundColor(TextColor.Factory.fromString("#ffffff"));
                    graphics.putString(new TerminalPosition(x + j * 3, y + i * 2), "█");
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
